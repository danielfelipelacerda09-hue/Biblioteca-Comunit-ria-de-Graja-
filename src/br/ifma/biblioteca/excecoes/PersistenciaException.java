package br.ifma.biblioteca.excecoes;

/** Falha ao ler ou gravar os dados em disco. */
public class PersistenciaException extends BibliotecaException {

    public PersistenciaException(String mensagem) {
        super(mensagem);
    }

    public PersistenciaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
