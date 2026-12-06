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
        // TODO: INSERT se id == 0 (depois setId com Conexao.ultimoId), senão UPDATE; usar PreparedStatement; SQLException -> PersistenciaException
        throw new UnsupportedOperationException("TODO: implementar LeitorDAO.salvar");
    }

    @Override
    public List<Leitor> buscarTodos() throws PersistenciaException {
        // TODO: SELECT * ORDER BY id e montar os objetos; SQLException -> PersistenciaException
        throw new UnsupportedOperationException("TODO: implementar LeitorDAO.buscarTodos");
    }

    Leitor buscarPorId(int id) throws PersistenciaException {
        // TODO: devolver o objeto pelo id (use o cache do DAO)
        throw new UnsupportedOperationException("TODO: implementar LeitorDAO.buscarPorId");
    }

    @Override
    public void remover(int id) throws PersistenciaException {
        // TODO: DELETE ... WHERE id = ?; SQLException -> PersistenciaException
        throw new UnsupportedOperationException("TODO: implementar LeitorDAO.remover");
    }

    private Leitor montar(ResultSet rs) throws SQLException, DadosInvalidosException {
        // TODO: criar o objeto certo conforme a coluna "tipo"
        throw new UnsupportedOperationException("TODO: implementar LeitorDAO.montar");
    }
}
