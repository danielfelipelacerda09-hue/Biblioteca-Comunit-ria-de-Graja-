package br.ifma.biblioteca.excecoes;

/** Leitor com multa pendente não pode fazer novos empréstimos. */
public class LeitorComMultaException extends BibliotecaException {

    public LeitorComMultaException(String mensagem) {
        super(mensagem);
    }
}
