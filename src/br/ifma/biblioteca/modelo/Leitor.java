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
        if (nome == null || nome.isBlank()) {
            throw new DadosInvalidosException("O nome do leitor não pode ser vazio.");
        }
        if (documento == null || documento.isBlank()) {
            throw new DadosInvalidosException("O documento do leitor não pode ser vazio.");
        }
        if (email != null && !email.isBlank() && !email.contains("@")) {
            throw new DadosInvalidosException("O e-mail informado é inválido.");
        }
        this.id = id;
        this.nome = nome.trim();
        this.documento = documento.trim();
        this.email = (email == null) ? "" : email.trim();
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
