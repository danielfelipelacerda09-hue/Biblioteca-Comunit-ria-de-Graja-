package br.ifma.biblioteca.excecoes;

/** Material que só pode ser consultado no local. */
public class ConsultaLocalException extends BibliotecaException {

    public ConsultaLocalException(String mensagem) {
        super(mensagem);
    }
}
