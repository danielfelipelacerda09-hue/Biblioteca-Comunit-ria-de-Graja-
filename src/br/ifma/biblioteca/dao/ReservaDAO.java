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
        // TODO: guardar os campos específicos deste tipo e validar quando houver regra
        throw new UnsupportedOperationException("TODO: implementar ReservaDAO.ReservaDAO");
    }

    @Override
    public void salvar(Reserva r) throws PersistenciaException {
        // TODO: INSERT se id == 0 (depois setId com Conexao.ultimoId), senão UPDATE; usar PreparedStatement; SQLException -> PersistenciaException
        throw new UnsupportedOperationException("TODO: implementar ReservaDAO.salvar");
    }

    @Override
    public List<Reserva> buscarTodos() throws PersistenciaException {
        // TODO: SELECT * ORDER BY id e montar os objetos; SQLException -> PersistenciaException
        throw new UnsupportedOperationException("TODO: implementar ReservaDAO.buscarTodos");
    }

    @Override
    public void remover(int id) throws PersistenciaException {
        // TODO: DELETE ... WHERE id = ?; SQLException -> PersistenciaException
        throw new UnsupportedOperationException("TODO: implementar ReservaDAO.remover");
    }
}
