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
        // TODO: guardar os campos específicos deste tipo e validar quando houver regra
        throw new UnsupportedOperationException("TODO: implementar EmprestimoDAO.EmprestimoDAO");
    }

    @Override
    public void salvar(Emprestimo e) throws PersistenciaException {
        // TODO: INSERT se id == 0 (depois setId com Conexao.ultimoId), senão UPDATE; usar PreparedStatement; SQLException -> PersistenciaException
        throw new UnsupportedOperationException("TODO: implementar EmprestimoDAO.salvar");
    }

    @Override
    public List<Emprestimo> buscarTodos() throws PersistenciaException {
        // TODO: SELECT * ORDER BY id e montar os objetos; SQLException -> PersistenciaException
        throw new UnsupportedOperationException("TODO: implementar EmprestimoDAO.buscarTodos");
    }

    @Override
    public void remover(int id) throws PersistenciaException {
        // TODO: DELETE ... WHERE id = ?; SQLException -> PersistenciaException
        throw new UnsupportedOperationException("TODO: implementar EmprestimoDAO.remover");
    }
}
