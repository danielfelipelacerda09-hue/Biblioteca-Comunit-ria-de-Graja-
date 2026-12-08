package br.ifma.biblioteca.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;
import br.ifma.biblioteca.excecoes.PersistenciaException;
import br.ifma.biblioteca.modelo.*;

/**
 * Grava os materiais (todos os tipos numa única tabela, com a coluna "tipo").
 * Mantém um cache por id para que os outros DAOs enxerguem os MESMOS objetos.
 */
public class MaterialDAO implements Persistivel<Material> {

    private static final String COLUNAS =
            "tipo,titulo,autor,assunto,disponivel,isbn,raro,edicao,data_edicao,duracao,narrador";

    private final Map<Integer, Material> cache = new HashMap<>();

    @Override
    public void salvar(Material m) throws PersistenciaException {
        boolean novo = m.getId() == 0;
        String sql = novo
                ? "INSERT INTO material (" + COLUNAS + ") VALUES (?,?,?,?,?,?,?,?,?,?,?)"
                : "UPDATE material SET tipo=?,titulo=?,autor=?,assunto=?,disponivel=?,isbn=?,"
                  + "raro=?,edicao=?,data_edicao=?,duracao=?,narrador=? WHERE id=?";
        try (Connection c = Conexao.abrir(); PreparedStatement ps = c.prepareStatement(sql)) {
            String isbn = null;
            int raro = 0;
            int edicao = 0;
            String dataEdicao = null;
            int duracao = 0;
            String narrador = null;
            if (m instanceof Livro l) {
                isbn = l.getIsbn();
                raro = l.isRaro() ? 1 : 0;
            } else if (m instanceof Revista r) {
                edicao = r.getEdicao();
            } else if (m instanceof Jornal j) {
                dataEdicao = j.getDataEdicao().toString();
            } else if (m instanceof DVD d) {
                duracao = d.getDuracaoMin();
            } else if (m instanceof Audiolivro a) {
                narrador = a.getNarrador();
            }
            ps.setString(1, m.getClass().getSimpleName());
            ps.setString(2, m.getTitulo());
            ps.setString(3, m.getAutor());
            ps.setString(4, m.getAssunto());
            ps.setInt(5, m.isDisponivel() ? 1 : 0);
            ps.setString(6, isbn);
            ps.setInt(7, raro);
            ps.setInt(8, edicao);
            ps.setString(9, dataEdicao);
            ps.setInt(10, duracao);
            ps.setString(11, narrador);
            if (!novo) {
                ps.setInt(12, m.getId());
            }
            ps.executeUpdate();
            if (novo) {
                m.setId(Conexao.ultimoId(c));
            }
            cache.put(m.getId(), m);
        } catch (SQLException e) {
            throw new PersistenciaException("Falha ao gravar o material no disco.", e);
        }
    }

    @Override
    public List<Material> buscarTodos() throws PersistenciaException {
        List<Material> lista = new ArrayList<>();
        try (Connection c = Conexao.abrir();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM material ORDER BY id")) {
            while (rs.next()) {
                int id = rs.getInt("id");
                Material m = cache.get(id);
                if (m == null) {
                    m = montar(rs);
                    cache.put(id, m);
                }
                lista.add(m);
            }
        } catch (SQLException | DadosInvalidosException e) {
            throw new PersistenciaException("Falha ao ler os materiais do disco.", e);
        }
        return lista;
    }

    /** Usado pelos DAOs de empréstimo e reserva para resolver o material pelo id. */
    Material buscarPorId(int id) throws PersistenciaException {
        if (!cache.containsKey(id)) {
            buscarTodos();
        }
        return cache.get(id);
    }

    @Override
    public void remover(int id) throws PersistenciaException {
        try (Connection c = Conexao.abrir();
             PreparedStatement ps = c.prepareStatement("DELETE FROM material WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
            cache.remove(id);
        } catch (SQLException e) {
            throw new PersistenciaException("Falha ao remover o material do disco.", e);
        }
    }

    private Material montar(ResultSet rs) throws SQLException, DadosInvalidosException {
        int id = rs.getInt("id");
        String tipo = rs.getString("tipo");
        String titulo = rs.getString("titulo");
        String autor = rs.getString("autor");
        String assunto = rs.getString("assunto");
        Material m = switch (tipo) {
            case "Livro" -> new Livro(id, titulo, autor, assunto,
                    rs.getString("isbn"), rs.getInt("raro") == 1);
            case "Revista" -> new Revista(id, titulo, autor, assunto, rs.getInt("edicao"));
            case "Jornal" -> new Jornal(id, titulo, autor, assunto,
                    LocalDate.parse(rs.getString("data_edicao")));
            case "DVD" -> new DVD(id, titulo, autor, assunto, rs.getInt("duracao"));
            case "Audiolivro" -> new Audiolivro(id, titulo, autor, assunto, rs.getString("narrador"));
            default -> throw new DadosInvalidosException("Tipo de material desconhecido: " + tipo);
        };
        m.setDisponivel(rs.getInt("disponivel") == 1);
        return m;
    }
}
