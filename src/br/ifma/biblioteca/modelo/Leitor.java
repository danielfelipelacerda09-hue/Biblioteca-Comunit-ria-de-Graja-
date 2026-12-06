package br.ifma.biblioteca.modelo;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;

/** Classe abstrata: cada perfil de leitor tem um limite diferente de empréstimos. */
public abstract class Leitor {

    private int id;
    private String nome;
    private String documento;
    private String email;

    protected Leitor(int id, String nome, String documento, String email)
            throws DadosInvalidosException {
        // TODO: validar nome e documento (não vazios) e e-mail (se informado, precisa conter @); guardar os campos
        throw new UnsupportedOperationException("TODO: implementar Leitor.Leitor");
    }

    /** Quantidade máxima de materiais emprestados ao mesmo tempo. */
    public abstract int limiteEmprestimos();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public String getDocumento() { return documento; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " #" + id + " - " + nome;
    }
}
