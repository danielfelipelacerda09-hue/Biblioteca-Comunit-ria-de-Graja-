package br.ifma.biblioteca.modelo;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;

public class Revista extends Material {

    private static final int PRAZO_DIAS = 7;
    private static final double MULTA_POR_DIA = 0.50;

    private int edicao;

    public Revista(int id, String titulo, String autor, String assunto, int edicao)
            throws DadosInvalidosException {
        super(id, titulo, autor, assunto);
        // TODO: guardar os campos específicos deste tipo e validar quando houver regra
        throw new UnsupportedOperationException("TODO: implementar Revista.Revista");
    }

    @Override
    public int prazoEmprestimoDias() {
        // TODO: retornar o prazo de empréstimo em dias deste tipo (tabela de regras no README)
        throw new UnsupportedOperationException("TODO: implementar Revista.prazoEmprestimoDias");
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        // TODO: multa por dia deste tipo x dias de atraso (nunca negativa; ver tabela no README)
        throw new UnsupportedOperationException("TODO: implementar Revista.calcularMulta");
    }

    public int getEdicao() { return edicao; }
}
