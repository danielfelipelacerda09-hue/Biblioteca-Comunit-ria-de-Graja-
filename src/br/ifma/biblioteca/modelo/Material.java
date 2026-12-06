package br.ifma.biblioteca.modelo;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;

/**
 * Classe abstrata que representa qualquer item do acervo.
 * Cada tipo define o próprio prazo de empréstimo e a própria regra de multa
 * (polimorfismo).
 */
public abstract class Material implements Reservavel {

    private int id;
    private String titulo;
    private String autor;
    private String assunto;
    private boolean disponivel;

    protected Material(int id, String titulo, String autor, String assunto)
            throws DadosInvalidosException {
        // TODO: validar título e autor (não podem ser vazios -> DadosInvalidosException), guardar os campos e iniciar disponivel = true
        throw new UnsupportedOperationException("TODO: implementar Material.Material");
    }

    /** Prazo de empréstimo, em dias, conforme o tipo do material. */
    public abstract int prazoEmprestimoDias();

    /** Multa total para o número de dias de atraso, conforme o tipo do material. */
    public abstract double calcularMulta(int diasAtraso);

    /** Por padrão o material pode sair da biblioteca; subclasses podem restringir. */
    public boolean podeEmprestar() {
        return true;
    }

    /** Por padrão o material pode ser reservado; subclasses podem restringir. */
    @Override
    public boolean podeReservar() {
        return true;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getAssunto() { return assunto; }

    public void setTitulo(String titulo) throws DadosInvalidosException {
        // TODO: validar (não vazio -> DadosInvalidosException) e guardar
        throw new UnsupportedOperationException("TODO: implementar Material.setTitulo");
    }

    public void setAutor(String autor) throws DadosInvalidosException {
        // TODO: validar (não vazio -> DadosInvalidosException) e guardar
        throw new UnsupportedOperationException("TODO: implementar Material.setAutor");
    }

    public void setAssunto(String assunto) {
        this.assunto = (assunto == null) ? "" : assunto.trim();
    }

    /** Texto de situação usado nas telas e pesquisas. */
    public String situacao() {
        // TODO: retornar "Somente consulta local", "Disponível" ou "Emprestado"
        throw new UnsupportedOperationException("TODO: implementar Material.situacao");
    }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " #" + id + " - " + titulo + " (" + autor + ")";
    }
}
