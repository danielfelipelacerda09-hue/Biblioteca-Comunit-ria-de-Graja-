package br.ifma.biblioteca.modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;

public class Emprestimo {

    private int id;
    private Material material;
    private Leitor leitor;
    private LocalDate dataRetirada;
    private LocalDate dataPrevista;
    private LocalDate dataDevolucao;
    private Multa multa; // 0..1

    /** A data prevista é calculada pelo prazo do tipo de material. */
    public Emprestimo(int id, Material material, Leitor leitor, LocalDate dataRetirada)
            throws DadosInvalidosException {
        // TODO: validar material, leitor e data de retirada (não pode ser futura); calcular dataPrevista = retirada + prazo do material
        throw new UnsupportedOperationException("TODO: implementar Emprestimo.Emprestimo");
    }

    public boolean estaAberto() {
        // TODO: true enquanto não houver data de devolução
        throw new UnsupportedOperationException("TODO: implementar Emprestimo.estaAberto");
    }

    /** Em aberto: compara com hoje. Encerrado: compara com a data da devolução. */
    public boolean estaAtrasado() {
        // TODO: true se houver dias de atraso
        throw new UnsupportedOperationException("TODO: implementar Emprestimo.estaAtrasado");
    }

    public int diasAtraso() {
        // TODO: dias entre a data prevista e (devolução ou hoje); nunca negativo (ChronoUnit.DAYS)
        throw new UnsupportedOperationException("TODO: implementar Emprestimo.diasAtraso");
    }

    /**
     * Encerra o empréstimo. Se houve atraso, gera a multa usando a regra
     * do tipo de material. Retorna a multa ou null se não houve atraso.
     */
    public Multa registrarDevolucao(LocalDate dataDevolucao) throws DadosInvalidosException {
        // TODO: validar a data, guardar dataDevolucao e, se houver atraso, criar a Multa com material.calcularMulta(dias)
        throw new UnsupportedOperationException("TODO: implementar Emprestimo.registrarDevolucao");
    }

    /** Usado pelo DAO para restaurar a devolução e a multa gravadas. */
    public void restaurarDevolucao(LocalDate dataDevolucao, Multa multa) {
        // TODO: usado pelo DAO: guardar dataDevolucao e multa lidas do banco
        throw new UnsupportedOperationException("TODO: implementar Emprestimo.restaurarDevolucao");
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Material getMaterial() { return material; }
    public Leitor getLeitor() { return leitor; }
    public LocalDate getDataRetirada() { return dataRetirada; }
    public LocalDate getDataPrevista() { return dataPrevista; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public Multa getMulta() { return multa; }
}
