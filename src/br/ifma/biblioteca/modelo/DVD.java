package br.ifma.biblioteca.modelo;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;

public class DVD extends Material {

    private static final int PRAZO_DIAS = 3;
    private static final double MULTA_POR_DIA = 2.00;

    private int duracaoMin;

    public DVD(int id, String titulo, String autor, String assunto, int duracaoMin)
            throws DadosInvalidosException {
        super(id, titulo, autor, assunto);
        // TODO: guardar os campos específicos deste tipo e validar quando houver regra
        throw new UnsupportedOperationException("TODO: implementar DVD.DVD");
    }

    @Override
    public int prazoEmprestimoDias() {
        // TODO: retornar o prazo de empréstimo em dias deste tipo (tabela de regras no README)
        throw new UnsupportedOperationException("TODO: implementar DVD.prazoEmprestimoDias");
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        // TODO: multa por dia deste tipo x dias de atraso (nunca negativa; ver tabela no README)
        throw new UnsupportedOperationException("TODO: implementar DVD.calcularMulta");
    }

    public int getDuracaoMin() { return duracaoMin; }
}
