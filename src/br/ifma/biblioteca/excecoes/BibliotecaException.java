package br.ifma.biblioteca.excecoes;

/** Raiz de todas as exceções de negócio do sistema (classe abstrata). */
public abstract class BibliotecaException extends Exception {

    public BibliotecaException(String mensagem) {
        super(mensagem);
    }

    public BibliotecaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
