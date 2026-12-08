package br.ifma.biblioteca.modelo;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;

public class Revista extends Material {

    private static final int PRAZO_DIAS = 7;
    private static final double MULTA_POR_DIA = 0.50;

    private int edicao;

    public Revista(int id, String titulo, String autor, String assunto, int edicao)
            throws DadosInvalidosException {
        super(id, titulo, autor, assunto);
        if (edicao < 0) {
            throw new DadosInvalidosException("A edição da revista não pode ser negativa.");
        }
        this.edicao = edicao;
    }

    @Override
    public int prazoEmprestimoDias() {
        return PRAZO_DIAS;
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        return Math.max(0, diasAtraso) * MULTA_POR_DIA;
    }

    public int getEdicao() { return edicao; }
}
