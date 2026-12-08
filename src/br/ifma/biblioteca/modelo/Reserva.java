package br.ifma.biblioteca.modelo;

import java.time.LocalDate;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;

public class Reserva {

    private int id;
    private Material material;
    private Leitor leitor;
    private LocalDate dataReserva;
    private boolean avisada;

    public Reserva(int id, Material material, Leitor leitor, LocalDate dataReserva)
            throws DadosInvalidosException {
        if (material == null || leitor == null) {
            throw new DadosInvalidosException("Reserva precisa de material e leitor.");
        }
        if (!material.podeReservar()) {
            throw new DadosInvalidosException("Este material não pode ser reservado.");
        }
        this.id = id;
        this.material = material;
        this.leitor = leitor;
        this.dataReserva = (dataReserva == null) ? LocalDate.now() : dataReserva;
        this.avisada = false;
    }

    public void marcarComoAvisada() {
        this.avisada = true;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Material getMaterial() { return material; }
    public Leitor getLeitor() { return leitor; }
    public LocalDate getDataReserva() { return dataReserva; }
    public boolean isAvisada() { return avisada; }
}
