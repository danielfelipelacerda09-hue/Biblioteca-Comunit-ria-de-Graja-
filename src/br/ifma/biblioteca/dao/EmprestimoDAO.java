package br.ifma.biblioteca.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;
import br.ifma.biblioteca.excecoes.PersistenciaException;
import br.ifma.biblioteca.modelo.Emprestimo;
import br.ifma.biblioteca.modelo.Leitor;
import br.ifma.biblioteca.modelo.Material;
import br.ifma.biblioteca.modelo.Multa;

/** Grava empréstimos (abertos e encerrados) e a multa de cada um. */
public class EmprestimoDAO implements Persistivel<Emprestimo> {

    private final MaterialDAO materialDAO;
    private final LeitorDAO leitorDAO;

    public EmprestimoDAO(MaterialDAO materialDAO, LeitorDAO leitorDAO) {
        this.materialDAO = materialDAO;
        this.leitorDAO = leitorDAO;
    }

    @Override
    public void salvar(Emprestimo e) throws PersistenciaException {
        boolean novo = e.getId() == 0;
        String sql = novo
                ? "INSERT INTO emprestimo (material_id,leitor_id,data_retirada,data_prevista,"
                  + "data_devolucao,multa_valor,multa_paga) VALUES (?,?,?,?,?,?,?)"
                : "UPDATE emprestimo SET material_id=?,leitor_id=?,data_retirada=?,data_prevista=?,"
                  + "data_devolucao=?,multa_valor=?,multa_paga=? WHERE id=?";
        try (Connection c = Conexao.abrir(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, e.getMaterial().getId());
            ps.setInt(2, e.getLeitor().getId());
            ps.setString(3, e.getDataRetirada().toString());
            ps.setString(4, e.getDataPrevista().toString());
            ps.setString(5, e.getDataDevolucao() == null ? null : e.getDataDevolucao().toString());
            Multa multa = e.getMulta();
            if (multa == null) {
                ps.setNull(6, Types.REAL);
                ps.setInt(7, 0);
            } else {
                ps.setDouble(6, multa.getValor());
                ps.setInt(7, multa.isPaga() ? 1 : 0);
            }
            if (!novo) {
                ps.setInt(8, e.getId());
            }
            ps.executeUpdate();
            if (novo) {
                e.setId(Conexao.ultimoId(c));
            }
        } catch (SQLException ex) {
            throw new PersistenciaException("Falha ao gravar o empréstimo no disco.", ex);
        }
    }

    @Override
    public List<Emprestimo> buscarTodos() throws PersistenciaException {
        List<Emprestimo> lista = new ArrayList<>();
        try (Connection c = Conexao.abrir();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM emprestimo ORDER BY id")) {
            while (rs.next()) {
                int id = rs.getInt("id");
                Material material = materialDAO.buscarPorId(rs.getInt("material_id"));
                Leitor leitor = leitorDAO.buscarPorId(rs.getInt("leitor_id"));
                if (material == null || leitor == null) {
                    throw new PersistenciaException("Dados inconsistentes: empréstimo " + id
                            + " aponta para material ou leitor inexistente.");
                }
                Emprestimo e = new Emprestimo(id, material, leitor,
                        LocalDate.parse(rs.getString("data_retirada")));
                String devolucao = rs.getString("data_devolucao");
                if (devolucao != null) {
                    double valor = rs.getDouble("multa_valor");
                    Multa multa = rs.wasNull() ? null
                            : new Multa(id, valor, rs.getInt("multa_paga") == 1);
                    e.restaurarDevolucao(LocalDate.parse(devolucao), multa);
                }
                lista.add(e);
            }
        } catch (SQLException | DadosInvalidosException ex) {
            throw new PersistenciaException("Falha ao ler os empréstimos do disco.", ex);
        }
        return lista;
    }

    @Override
    public void remover(int id) throws PersistenciaException {
        try (Connection c = Conexao.abrir();
             PreparedStatement ps = c.prepareStatement("DELETE FROM emprestimo WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Falha ao remover o empréstimo do disco.", e);
        }
    }
}
