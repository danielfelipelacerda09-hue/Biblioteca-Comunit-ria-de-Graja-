package br.ifma.biblioteca.modelo;

public class Multa {

    private int id;
    private double valor;
    private boolean paga;

    public Multa(int id, double valor) {
        // TODO: guardar os campos (paga começa false)
        throw new UnsupportedOperationException("TODO: implementar Multa.Multa");
    }

    /** Usado ao restaurar a multa gravada no banco. */
    public Multa(int id, double valor, boolean paga) {
        // TODO: guardar os campos (paga começa false)
        throw new UnsupportedOperationException("TODO: implementar Multa.Multa");
    }

    public void quitar() {
        // TODO: marcar a multa como paga
        throw new UnsupportedOperationException("TODO: implementar Multa.quitar");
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
