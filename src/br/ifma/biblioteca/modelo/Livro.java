package br.ifma.biblioteca.modelo;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;

public class Livro extends Material {

    private static final int PRAZO_DIAS = 14;
    private static final double MULTA_POR_DIA = 1.00;

    private String isbn;
    private boolean raro;

    public Livro(int id, String titulo, String autor, String assunto,
                 String isbn, boolean raro) throws DadosInvalidosException {
        super(id, titulo, autor, assunto);
        // TODO: guardar os campos específicos deste tipo e validar quando houver regra
        throw new UnsupportedOperationException("TODO: implementar Livro.Livro");
    }

    @Override
    public int prazoEmprestimoDias() {
        // TODO: retornar o prazo de empréstimo em dias deste tipo (tabela de regras no README)
        throw new UnsupportedOperationException("TODO: implementar Livro.prazoEmprestimoDias");
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        // TODO: multa por dia deste tipo x dias de atraso (nunca negativa; ver tabela no README)
        throw new UnsupportedOperationException("TODO: implementar Livro.calcularMulta");
    }

    /** Obras raras só podem ser consultadas no local. */
    @Override
    public boolean podeEmprestar() {
        // TODO: definir se este material pode sair da biblioteca (obra rara e jornal: não)
        throw new UnsupportedOperationException("TODO: implementar Livro.podeEmprestar");
    }

    @Override
    public boolean podeReservar() {
        // TODO: definir se este material pode ser reservado
        throw new UnsupportedOperationException("TODO: implementar Livro.podeReservar");
    }

    public String getIsbn() { return isbn; }
    public boolean isRaro() { return raro; }
}
