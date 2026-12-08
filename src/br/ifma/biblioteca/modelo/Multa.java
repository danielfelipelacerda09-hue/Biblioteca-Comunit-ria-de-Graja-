package br.ifma.biblioteca.modelo;

public class Multa {

    private int id;
    private double valor;
    private boolean paga;

    public Multa(int id, double valor) {
        this.id = id;
        this.valor = valor;
        this.paga = false;
    }

    /** Usado ao restaurar a multa gravada no banco. */
    public Multa(int id, double valor, boolean paga) {
        this.id = id;
        this.valor = valor;
        this.paga = paga;
    }

    public void quitar() {
        this.paga = true;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public double getValor() { return valor; }
    public boolean isPaga() { return paga; }

    @Override
    public String toString() {
        return String.format("Multa R$ %.2f (%s)", valor, paga ? "paga" : "pendente");
    }
}
