package br.ifma.biblioteca.excecoes;

/** Leitor atingiu o limite de materiais emprestados. */
public class LimiteEmprestimosException extends BibliotecaException {

    public LimiteEmprestimosException(String mensagem) {
        super(mensagem);
    }
}
