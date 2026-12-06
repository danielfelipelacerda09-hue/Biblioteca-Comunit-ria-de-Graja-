package br.ifma.biblioteca.modelo;

import java.time.LocalDate;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;

/** Jornal antigo: só consulta local, nunca sai da biblioteca e não é reservável. */
public class Jornal extends Material {

    private LocalDate dataEdicao;

    public Jornal(int id, String titulo, String autor, String assunto, LocalDate dataEdicao)
            throws DadosInvalidosException {
        super(id, titulo, autor, assunto);
        // TODO: guardar os campos específicos deste tipo e validar quando houver regra
        throw new UnsupportedOperationException("TODO: implementar Jornal.Jornal");
    }

    @Override
    public int prazoEmprestimoDias() {
        // TODO: retornar o prazo de empréstimo em dias deste tipo (tabela de regras no README)
        throw new UnsupportedOperationException("TODO: implementar Jornal.prazoEmprestimoDias");
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        // TODO: multa por dia deste tipo x dias de atraso (nunca negativa; ver tabela no README)
        throw new UnsupportedOperationException("TODO: implementar Jornal.calcularMulta");
    }

    @Override
    public boolean podeEmprestar() {
        // TODO: definir se este material pode sair da biblioteca (obra rara e jornal: não)
        throw new UnsupportedOperationException("TODO: implementar Jornal.podeEmprestar");
    }

    @Override
    public boolean podeReservar() {
        // TODO: definir se este material pode ser reservado
        throw new UnsupportedOperationException("TODO: implementar Jornal.podeReservar");
    }

    public LocalDate getDataEdicao() { return dataEdicao; }
}
