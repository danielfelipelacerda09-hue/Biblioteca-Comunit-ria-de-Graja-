package br.ifma.biblioteca.excecoes;

/** Dados incompletos ou inválidos (título vazio, data impossível...). */
public class DadosInvalidosException extends BibliotecaException {

    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }
}
