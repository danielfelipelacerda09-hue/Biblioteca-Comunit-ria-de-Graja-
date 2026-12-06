package br.ifma.biblioteca.modelo;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;

public class Audiolivro extends Material {

    private static final int PRAZO_DIAS = 7;
    private static final double MULTA_POR_DIA = 1.50;

    private String narrador;

    public Audiolivro(int id, String titulo, String autor, String assunto, String narrador)
            throws DadosInvalidosException {
        super(id, titulo, autor, assunto);
        // TODO: guardar os campos específicos deste tipo e validar quando houver regra
        throw new UnsupportedOperationException("TODO: implementar Audiolivro.Audiolivro");
    }

    @Override
    public int prazoEmprestimoDias() {
        // TODO: retornar o prazo de empréstimo em dias deste tipo (tabela de regras no README)
        throw new UnsupportedOperationException("TODO: implementar Audiolivro.prazoEmprestimoDias");
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        // TODO: multa por dia deste tipo x dias de atraso (nunca negativa; ver tabela no README)
        throw new UnsupportedOperationException("TODO: implementar Audiolivro.calcularMulta");
    }

    public String getNarrador() { return narrador; }
}
