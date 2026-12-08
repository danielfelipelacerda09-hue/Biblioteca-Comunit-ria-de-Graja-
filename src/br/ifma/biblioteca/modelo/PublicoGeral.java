package br.ifma.biblioteca.modelo;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;

public class PublicoGeral extends Leitor {

    private static final int LIMITE = 2;

    public PublicoGeral(int id, String nome, String documento, String email)
            throws DadosInvalidosException {
        super(id, nome, documento, email);
    }

    @Override
    public int limiteEmprestimos() {
        return LIMITE;
    }
}
