package br.ifma.biblioteca.modelo;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;

public class DVD extends Material {

    private static final int PRAZO_DIAS = 3;
    private static final double MULTA_POR_DIA = 2.00;

    private int duracaoMin;

    public DVD(int id, String titulo, String autor, String assunto, int duracaoMin)
            throws DadosInvalidosException {
        super(id, titulo, autor, assunto);
        if (duracaoMin <= 0) {
            throw new DadosInvalidosException("A duração do DVD deve ser maior que zero.");
        }
        this.duracaoMin = duracaoMin;
    }

    @Override
    public int prazoEmprestimoDias() {
        return PRAZO_DIAS;
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        return Math.max(0, diasAtraso) * MULTA_POR_DIA;
    }

    public int getDuracaoMin() { return duracaoMin; }
}
