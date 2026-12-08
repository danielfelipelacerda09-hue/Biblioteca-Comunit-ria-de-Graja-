package br.ifma.biblioteca;

import java.time.LocalDate;

import br.ifma.biblioteca.excecoes.BibliotecaException;
import br.ifma.biblioteca.modelo.*;

/** Teste rápido dentro console: prazos diferentes, multas diferentes e dados inválidos. */
public class TesteModelo {

    public static void main(String[] args) {
        try {
            Leitor ana = new Estudante(1, "Ana Souza", "123.456", "ana@email.com");
            Material livro = new Livro(1, "Dom Casmurro", "Machado de Assis", "Romance", "978-85", false);
            Material dvd = new DVD(2, "Documentário Cerrado", "TV Escola", "Natureza", 90);

            LocalDate hoje = LocalDate.now().minusDays(20);
            Emprestimo e1 = new Emprestimo(1, livro, ana, hoje);
            Emprestimo e2 = new Emprestimo(2, dvd, ana, hoje);

            System.out.println("Livro: devolver até " + e1.getDataPrevista());
            System.out.println("DVD:   devolver até " + e2.getDataPrevista());

            System.out.println("Multa do livro: " + e1.registrarDevolucao(LocalDate.now()));
            System.out.println("Multa do DVD:   " + e2.registrarDevolucao(LocalDate.now()));

            new DVD(3, "", "Alguém", "Teste", 60); // deve lançar exceção
        } catch (BibliotecaException e) {
            System.out.println("Erro tratado: " + e.getMessage());
        }
    }
}
