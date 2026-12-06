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
        // TODO: INSERT se id == 0 (depois setId com Conexao.ultimoId), senão UPDATE; usar PreparedStatement; SQLException -> PersistenciaException
        throw new UnsupportedOperationException("TODO: implementar MaterialDAO.salvar");
    }

    @Override
    public List<Material> buscarTodos() throws PersistenciaException {
        // TODO: SELECT * ORDER BY id e montar os objetos; SQLException -> PersistenciaException
        throw new UnsupportedOperationException("TODO: implementar MaterialDAO.buscarTodos");
    }

    /** Usado pelos DAOs de empréstimo e reserva para resolver o material pelo id. */
    Material buscarPorId(int id) throws PersistenciaException {
        // TODO: devolver o objeto pelo id (use o cache do DAO)
        throw new UnsupportedOperationException("TODO: implementar MaterialDAO.buscarPorId");
    }

    @Override
    public void remover(int id) throws PersistenciaException {
        // TODO: DELETE ... WHERE id = ?; SQLException -> PersistenciaException
        throw new UnsupportedOperationException("TODO: implementar MaterialDAO.remover");
    }

    private Material montar(ResultSet rs) throws SQLException, DadosInvalidosException {
        // TODO: criar o objeto certo conforme a coluna "tipo"
        throw new UnsupportedOperationException("TODO: implementar MaterialDAO.montar");
    }
}
