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
        // TODO: validar material/leitor e se material.podeReservar(); guardar campos (dataReserva = hoje se nula)
        throw new UnsupportedOperationException("TODO: implementar Reserva.Reserva");
    }

    public void marcarComoAvisada() {
        // TODO: marcar avisada = true
        throw new UnsupportedOperationException("TODO: implementar Reserva.marcarComoAvisada");
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Material getMaterial() { return material; }
    public Leitor getLeitor() { return leitor; }
    public LocalDate getDataReserva() { return dataReserva; }
    public boolean isAvisada() { return avisada; }
}
