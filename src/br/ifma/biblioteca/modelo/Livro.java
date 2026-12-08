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
        this.isbn = (isbn == null) ? "" : isbn.trim();
        this.raro = raro;
    }

    @Override
    public int prazoEmprestimoDias() {
        return PRAZO_DIAS;
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        return Math.max(0, diasAtraso) * MULTA_POR_DIA;
    }

    /** Obras raras só podem ser consultadas no local. */
    @Override
    public boolean podeEmprestar() {
        return !raro;
    }

    @Override
    public boolean podeReservar() {
        return !raro;
    }

    public String getIsbn() { return isbn; }
    public boolean isRaro() { return raro; }
}
