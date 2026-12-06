package br.ifma.biblioteca.dao;

import java.util.List;

import br.ifma.biblioteca.excecoes.PersistenciaException;

/** Contrato de gravação e leitura em disco, igual para todos os DAOs. */
public interface Persistivel<T> {

    /** Insere (id == 0) ou atualiza o objeto. */
    void salvar(T objeto) throws PersistenciaException;

    List<T> buscarTodos() throws PersistenciaException;

    void remover(int id) throws PersistenciaException;
}
