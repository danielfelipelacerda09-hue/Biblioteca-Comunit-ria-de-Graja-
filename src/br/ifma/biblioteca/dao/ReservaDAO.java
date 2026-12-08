package br.ifma.biblioteca.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;
import br.ifma.biblioteca.excecoes.PersistenciaException;
import br.ifma.biblioteca.modelo.Leitor;
import br.ifma.biblioteca.modelo.Material;
import br.ifma.biblioteca.modelo.Reserva;

/** Grava as reservas. A ordem dos ids é a ordem da fila. */
public class ReservaDAO implements Persistivel<Reserva> {

    private final MaterialDAO materialDAO;
    private final LeitorDAO leitorDAO;

    public ReservaDAO(MaterialDAO materialDAO, LeitorDAO leitorDAO) {
        this.materialDAO = materialDAO;
        this.leitorDAO = leitorDAO;
    }

    @Override
    public void salvar(Reserva r) throws PersistenciaException {
        boolean novo = r.getId() == 0;
        String sql = novo
                ? "INSERT INTO reserva (material_id,leitor_id,data_reserva,avisada) VALUES (?,?,?,?)"
                : "UPDATE reserva SET material_id=?,leitor_id=?,data_reserva=?,avisada=? WHERE id=?";
        try (Connection c = Conexao.abrir(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, r.getMaterial().getId());
            ps.setInt(2, r.getLeitor().getId());
            ps.setString(3, r.getDataReserva().toString());
            ps.setInt(4, r.isAvisada() ? 1 : 0);
            if (!novo) {
                ps.setInt(5, r.getId());
            }
            ps.executeUpdate();
            if (novo) {
                r.setId(Conexao.ultimoId(c));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Falha ao gravar a reserva no disco.", e);
        }
    }

    @Override
    public List<Reserva> buscarTodos() throws PersistenciaException {
        List<Reserva> lista = new ArrayList<>();
        try (Connection c = Conexao.abrir();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM reserva ORDER BY id")) {
            while (rs.next()) {
                Material material = materialDAO.buscarPorId(rs.getInt("material_id"));
                Leitor leitor = leitorDAO.buscarPorId(rs.getInt("leitor_id"));
                if (material == null || leitor == null) {
                    continue; // reserva órfã: ignora
                }
                Reserva r = new Reserva(rs.getInt("id"), material, leitor,
                        LocalDate.parse(rs.getString("data_reserva")));
                if (rs.getInt("avisada") == 1) {
                    r.marcarComoAvisada();
                }
                lista.add(r);
            }
        } catch (SQLException | DadosInvalidosException e) {
            throw new PersistenciaException("Falha ao ler as reservas do disco.", e);
        }
        return lista;
    }

    @Override
    public void remover(int id) throws PersistenciaException {
        try (Connection c = Conexao.abrir();
             PreparedStatement ps = c.prepareStatement("DELETE FROM reserva WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Falha ao remover a reserva do disco.", e);
        }
    }
}
