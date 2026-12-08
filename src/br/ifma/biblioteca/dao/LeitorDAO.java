package br.ifma.biblioteca.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;
import br.ifma.biblioteca.excecoes.PersistenciaException;
import br.ifma.biblioteca.modelo.Estudante;
import br.ifma.biblioteca.modelo.Leitor;
import br.ifma.biblioteca.modelo.Professor;
import br.ifma.biblioteca.modelo.PublicoGeral;

/** Grava os leitores (todos os perfis numa tabela, com a coluna "tipo"). */
public class LeitorDAO implements Persistivel<Leitor> {

    private final Map<Integer, Leitor> cache = new HashMap<>();

    @Override
    public void salvar(Leitor l) throws PersistenciaException {
        boolean novo = l.getId() == 0;
        String sql = novo
                ? "INSERT INTO leitor (tipo,nome,documento,email) VALUES (?,?,?,?)"
                : "UPDATE leitor SET tipo=?,nome=?,documento=?,email=? WHERE id=?";
        try (Connection c = Conexao.abrir(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, l.getClass().getSimpleName());
            ps.setString(2, l.getNome());
            ps.setString(3, l.getDocumento());
            ps.setString(4, l.getEmail());
            if (!novo) {
                ps.setInt(5, l.getId());
            }
            ps.executeUpdate();
            if (novo) {
                l.setId(Conexao.ultimoId(c));
            }
            cache.put(l.getId(), l);
        } catch (SQLException e) {
            throw new PersistenciaException("Falha ao gravar o leitor no disco.", e);
        }
    }

    @Override
    public List<Leitor> buscarTodos() throws PersistenciaException {
        List<Leitor> lista = new ArrayList<>();
        try (Connection c = Conexao.abrir();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM leitor ORDER BY id")) {
            while (rs.next()) {
                int id = rs.getInt("id");
                Leitor l = cache.get(id);
                if (l == null) {
                    l = montar(rs);
                    cache.put(id, l);
                }
                lista.add(l);
            }
        } catch (SQLException | DadosInvalidosException e) {
            throw new PersistenciaException("Falha ao ler os leitores do disco.", e);
        }
        return lista;
    }

    Leitor buscarPorId(int id) throws PersistenciaException {
        if (!cache.containsKey(id)) {
            buscarTodos();
        }
        return cache.get(id);
    }

    @Override
    public void remover(int id) throws PersistenciaException {
        try (Connection c = Conexao.abrir();
             PreparedStatement ps = c.prepareStatement("DELETE FROM leitor WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
            cache.remove(id);
        } catch (SQLException e) {
            throw new PersistenciaException("Falha ao remover o leitor do disco.", e);
        }
    }

    private Leitor montar(ResultSet rs) throws SQLException, DadosInvalidosException {
        int id = rs.getInt("id");
        String tipo = rs.getString("tipo");
        String nome = rs.getString("nome");
        String doc = rs.getString("documento");
        String email = rs.getString("email");
        return switch (tipo) {
            case "Estudante" -> new Estudante(id, nome, doc, email);
            case "Professor" -> new Professor(id, nome, doc, email);
            case "PublicoGeral" -> new PublicoGeral(id, nome, doc, email);
            default -> throw new DadosInvalidosException("Tipo de leitor desconhecido: " + tipo);
        };
    }
}
