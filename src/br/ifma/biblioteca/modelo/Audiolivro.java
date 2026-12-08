package br.ifma.biblioteca.modelo;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;

public class Audiolivro extends Material {

    private static final int PRAZO_DIAS = 7;
    private static final double MULTA_POR_DIA = 1.50;

    private String narrador;

    public Audiolivro(int id, String titulo, String autor, String assunto, String narrador)
            throws DadosInvalidosException {
        super(id, titulo, autor, assunto);
        this.narrador = (narrador == null) ? "" : narrador.trim();
    }

    @Override
    public int prazoEmprestimoDias() {
        return PRAZO_DIAS;
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        return Math.max(0, diasAtraso) * MULTA_POR_DIA;
    }

    public String getNarrador() { return narrador; }
}
