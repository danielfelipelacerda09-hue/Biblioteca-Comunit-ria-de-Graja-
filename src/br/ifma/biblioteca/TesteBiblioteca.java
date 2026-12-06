package br.ifma.biblioteca;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

import br.ifma.biblioteca.dao.Persistivel;
import br.ifma.biblioteca.excecoes.BibliotecaException;
import br.ifma.biblioteca.modelo.*;
import br.ifma.biblioteca.servico.Biblioteca;

/**
 * Roteiro da demonstração (itens a-e) rodando no console, com DAOs em memória
 * (não precisa do driver SQLite).
 */
public class TesteBiblioteca {

    /** DAO falso que guarda tudo numa lista. */
    static class Memoria<T> implements Persistivel<T> {
        private final List<T> itens = new ArrayList<>();
        private final Function<T, Integer> getId;
        private final BiConsumer<T, Integer> setId;
        private int proximo = 1;

        Memoria(Function<T, Integer> getId, BiConsumer<T, Integer> setId) {
            this.getId = getId;
            this.setId = setId;
        }

        public void salvar(T o) {
            if (getId.apply(o) == 0) {
                setId.accept(o, proximo++);
                itens.add(o);
            }
        }

        public List<T> buscarTodos() { return new ArrayList<>(itens); }

        public void remover(int id) { itens.removeIf(o -> getId.apply(o) == id); }
    }

    interface Acao { void executa() throws BibliotecaException; }

    static void tenta(String titulo, Acao a) {
        try {
            a.executa();
            System.out.println("  [OK]   " + titulo);
        } catch (BibliotecaException e) {
            System.out.println("  [ERRO] " + titulo + " -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    public static void main(String[] args) throws Exception {
        Biblioteca b = new Biblioteca(
                new Memoria<Material>(Material::getId, Material::setId),
                new Memoria<Leitor>(Leitor::getId, Leitor::setId),
                new Memoria<Emprestimo>(Emprestimo::getId, Emprestimo::setId),
                new Memoria<Reserva>(Reserva::getId, Reserva::setId));

        System.out.println("a) Cadastros");
        Livro livro = new Livro(0, "Dom Casmurro", "Machado de Assis", "Romance", "978-85", false);
        Livro raro = new Livro(0, "Obra Rara de 1850", "Autor Antigo", "História", "000", true);
        Revista revista = new Revista(0, "Superinteressante", "Abril", "Ciência", 400);
        Jornal jornal = new Jornal(0, "Jornal de 1980", "Redação", "História", LocalDate.of(1980, 5, 1));
        DVD dvd = new DVD(0, "Documentário Cerrado", "TV Escola", "Natureza", 90);
        Audiolivro audio = new Audiolivro(0, "O Alquimista", "Paulo Coelho", "Romance", "Narrador X");
        for (Material m : new Material[] {livro, raro, revista, jornal, dvd, audio}) {
            b.cadastrarMaterial(m);
        }
        Estudante ana = new Estudante(0, "Ana", "111", "ana@email.com");
        Professor carlos = new Professor(0, "Carlos", "222", "");
        PublicoGeral rita = new PublicoGeral(0, "Rita", "333", "");
        b.cadastrarLeitor(ana);
        b.cadastrarLeitor(carlos);
        b.cadastrarLeitor(rita);
        System.out.println("  " + b.getMateriais().size() + " materiais, " + b.getLeitores().size() + " leitores");

        System.out.println("b) Livro e DVD para a Ana (prazos diferentes)");
        LocalDate retirada = LocalDate.now().minusDays(20);
        Emprestimo e1 = b.emprestar(livro, ana, retirada);
        Emprestimo e2 = b.emprestar(dvd, ana, retirada);
        System.out.println("  Livro até " + e1.getDataPrevista() + " | DVD até " + e2.getDataPrevista());

        System.out.println("c) Consulta local");
        tenta("emprestar jornal", () -> b.emprestar(jornal, carlos, LocalDate.now()));
        tenta("emprestar obra rara", () -> b.emprestar(raro, carlos, LocalDate.now()));
        tenta("emprestar livro já emprestado", () -> b.emprestar(livro, carlos, LocalDate.now()));

        System.out.println("d) Devolução com atraso");
        System.out.println("  " + b.devolver(livro, LocalDate.now()));
        System.out.println("  " + b.devolver(dvd, LocalDate.now()));
        tenta("Ana com multa pega revista", () -> b.emprestar(revista, ana, LocalDate.now()));
        tenta("devolver o que não está emprestado", () -> b.devolver(audio, LocalDate.now()));
        System.out.println("  Relatório: " + b.relatorioMultasPendentes());
        System.out.println("  Quitado: R$ " + b.quitarMultas(ana));
        tenta("Ana pega revista após quitar", () -> b.emprestar(revista, ana, LocalDate.now()));
        b.devolver(revista, LocalDate.now());

        System.out.println("e) Reserva e aviso");
        b.emprestar(revista, carlos, LocalDate.now());
        tenta("reservar jornal", () -> b.reservar(jornal, rita));
        tenta("Rita reserva a revista", () -> b.reservar(revista, rita));
        tenta("Rita reserva de novo", () -> b.reservar(revista, rita));
        b.devolver(revista, LocalDate.now());
        System.out.println("  AVISO para: " + b.getUltimaReservaAvisada().getLeitor().getNome());
        tenta("Ana tenta pegar a revista reservada", () -> b.emprestar(revista, ana, LocalDate.now()));
        tenta("Rita pega a revista reservada", () -> b.emprestar(revista, rita, LocalDate.now()));

        System.out.println("Extras");
        tenta("limite de Rita (2): 2º item", () -> b.emprestar(audio, rita, LocalDate.now()));
        tenta("limite de Rita (2): 3º item", () -> b.emprestar(livro, rita, LocalDate.now()));
        tenta("pesquisar vazio", () -> b.pesquisar("  "));
        System.out.println("  pesquisar 'romance': " + b.pesquisar("romance").size() + " resultado(s)");
        System.out.println("  pesquisar 'xyz': " + b.pesquisar("xyz").size() + " resultado(s)");
        tenta("remover material emprestado", () -> b.removerMaterial(audio.getId()));
        tenta("remover com histórico", () -> b.removerMaterial(livro.getId()));
        tenta("remover obra sem histórico", () -> b.removerMaterial(raro.getId()));
        tenta("leitor inexistente", () -> b.buscarLeitor(99));
        tenta("data de retirada futura", () -> b.emprestar(livro, carlos, LocalDate.now().plusDays(3)));
        System.out.println("  Abertos: " + b.emprestimosAbertos().size()
                + " | Atrasados: " + b.emprestimosAtrasados().size()
                + " | Histórico: " + b.historico().size());
    }
}
