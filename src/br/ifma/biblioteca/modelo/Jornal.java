package br.ifma.biblioteca.modelo;

import java.time.LocalDate;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;

/** Jornal antigo: só consulta local, nunca sai da biblioteca e não é reservável. */
public class Jornal extends Material {

    private LocalDate dataEdicao;

    public Jornal(int id, String titulo, String autor, String assunto, LocalDate dataEdicao)
            throws DadosInvalidosException {
        super(id, titulo, autor, assunto);
        if (dataEdicao == null || dataEdicao.isAfter(LocalDate.now())) {
            throw new DadosInvalidosException("A data de edição do jornal é inválida.");
        }
        this.dataEdicao = dataEdicao;
    }

    @Override
    public int prazoEmprestimoDias() {
        return 0; // nunca é emprestado
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        return 0.0; // sem empréstimo, sem multa
    }

    @Override
    public boolean podeEmprestar() {
        return false;
    }

    @Override
    public boolean podeReservar() {
        return false;
    }

    public LocalDate getDataEdicao() { return dataEdicao; }
}
