package br.ifma.biblioteca.excecoes;

/** Material já emprestado a outro leitor. */
public class MaterialIndisponivelException extends BibliotecaException {

    public MaterialIndisponivelException(String mensagem) {
        super(mensagem);
    }
}
