package br.ifma.biblioteca.modelo;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;

public class Professor extends Leitor {

    private static final int LIMITE = 5;

    public Professor(int id, String nome, String documento, String email)
            throws DadosInvalidosException {
        super(id, nome, documento, email);
        // TODO: guardar os campos específicos deste tipo e validar quando houver regra
        throw new UnsupportedOperationException("TODO: implementar Professor.Professor");
    }

    @Override
    public int limiteEmprestimos() {
        // TODO: retornar o limite de materiais emprestados ao mesmo tempo para este perfil (tabela no README)
        throw new UnsupportedOperationException("TODO: implementar Professor.limiteEmprestimos");
    }
}
