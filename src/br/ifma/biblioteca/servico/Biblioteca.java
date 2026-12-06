package br.ifma.biblioteca.servico;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import br.ifma.biblioteca.dao.EmprestimoDAO;
import br.ifma.biblioteca.dao.LeitorDAO;
import br.ifma.biblioteca.dao.MaterialDAO;
import br.ifma.biblioteca.dao.Persistivel;
import br.ifma.biblioteca.dao.ReservaDAO;
import br.ifma.biblioteca.excecoes.BibliotecaException;
import br.ifma.biblioteca.excecoes.ConsultaLocalException;
import br.ifma.biblioteca.excecoes.DadosInvalidosException;
import br.ifma.biblioteca.excecoes.LeitorComMultaException;
import br.ifma.biblioteca.excecoes.LimiteEmprestimosException;
import br.ifma.biblioteca.excecoes.MaterialIndisponivelException;
import br.ifma.biblioteca.excecoes.PersistenciaException;
import br.ifma.biblioteca.modelo.Emprestimo;
import br.ifma.biblioteca.modelo.Leitor;
import br.ifma.biblioteca.modelo.Material;
import br.ifma.biblioteca.modelo.Multa;
import br.ifma.biblioteca.modelo.Reserva;

/**
 * Concentra todas as regras do dia a dia da biblioteca. Mantém o acervo, os
 * leitores, os empréstimos e as reservas em memória e grava cada mudança
 * através dos DAOs (interface Persistivel).
 */
public class Biblioteca {

    private final Persistivel<Material> materialDAO;
    private final Persistivel<Leitor> leitorDAO;
    private final Persistivel<Emprestimo> emprestimoDAO;
    private final Persistivel<Reserva> reservaDAO;

    private final List<Material> materiais;
    private final List<Leitor> leitores;
    private final List<Emprestimo> emprestimos;
    private final List<Reserva> reservas;

    private Reserva ultimaReservaAvisada;

    /** Carrega tudo do disco (a ordem importa: materiais e leitores primeiro). */
    public Biblioteca(Persistivel<Material> materialDAO, Persistivel<Leitor> leitorDAO,
                      Persistivel<Emprestimo> emprestimoDAO, Persistivel<Reserva> reservaDAO)
            throws PersistenciaException {
        // TODO: guardar os DAOs e carregar tudo com buscarTodos (materiais e leitores ANTES de empréstimos e reservas)
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.Biblioteca");
    }

    /** Biblioteca ligada ao banco SQLite (biblioteca.db). */
    public static Biblioteca comSQLite() throws PersistenciaException {
        // TODO: criar MaterialDAO e LeitorDAO e passá-los aos DAOs de empréstimo e reserva
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.comSQLite");
    }

    // ------------------------------------------------------------ acervo

    public void cadastrarMaterial(Material material) throws BibliotecaException {
        // TODO: validar, salvar pelo DAO e adicionar na lista
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.cadastrarMaterial");
    }

    public void alterarMaterial(int id, String titulo, String autor, String assunto)
            throws BibliotecaException {
        // TODO: buscar o material, aplicar setTitulo/setAutor/setAssunto e salvar
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.alterarMaterial");
    }

    public void removerMaterial(int id) throws BibliotecaException {
        // TODO: recusar se estiver emprestado ou tiver histórico; apagar reservas; remover pelo DAO e da lista
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.removerMaterial");
    }

    public Material buscarMaterial(int id) throws DadosInvalidosException {
        // TODO: procurar pelo id; se não existir, DadosInvalidosException
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.buscarMaterial");
    }

    /** Pesquisa por título, autor ou assunto (sem diferenciar maiúsculas). */
    public List<Material> pesquisar(String termo) throws DadosInvalidosException {
        // TODO: termo vazio -> DadosInvalidosException; procurar em título, autor e assunto (sem diferenciar maiúsculas)
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.pesquisar");
    }

    // ----------------------------------------------------------- leitores

    public void cadastrarLeitor(Leitor leitor) throws BibliotecaException {
        // TODO: validar, salvar pelo DAO e adicionar na lista
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.cadastrarLeitor");
    }

    public Leitor buscarLeitor(int id) throws DadosInvalidosException {
        // TODO: procurar pelo id; se não existir, DadosInvalidosException
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.buscarLeitor");
    }

    // ------------------------------------------------- empréstimo/devolução

    public Emprestimo emprestar(Material material, Leitor leitor, LocalDate retirada)
            throws BibliotecaException {
        // TODO: checar nesta ordem: consulta local, já emprestado, multa pendente, limite do leitor, fila de reservas; depois criar Emprestimo, salvar e marcar o material indisponível
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.emprestar");
    }

    /**
     * Registra a devolução. Retorna a multa gerada (ou null se não houve atraso).
     * Se havia reserva, a primeira da fila fica marcada como avisada e pode
     * ser consultada em {@link #getUltimaReservaAvisada()}.
     */
    public Multa devolver(Material material, LocalDate dataDevolucao) throws BibliotecaException {
        // TODO: achar o empréstimo aberto (senão MaterialIndisponivelException), registrarDevolucao, liberar o material e avisar o primeiro da fila de reservas
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.devolver");
    }

    // ------------------------------------------------------------ reservas

    public Reserva reservar(Material material, Leitor leitor) throws BibliotecaException {
        // TODO: material precisa ser reservável e estar emprestado; leitor não pode estar repetido na fila
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.reservar");
    }

    /** Fila de reservas do material, na ordem em que foram feitas. */
    public List<Reserva> filaDe(Material material) {
        // TODO: reservas do material, na ordem em que foram feitas
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.filaDe");
    }

    public Reserva getUltimaReservaAvisada() {
        return ultimaReservaAvisada;
    }

    // -------------------------------------------------------------- multas

    public double multaPendente(Leitor leitor) {
        // TODO: somar as multas não pagas do leitor
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.multaPendente");
    }

    /** Quita todas as multas pendentes do leitor e retorna o total quitado. */
    public double quitarMultas(Leitor leitor) throws BibliotecaException {
        // TODO: quitar todas as multas pendentes do leitor, salvar e devolver o total (se não houver, DadosInvalidosException)
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.quitarMultas");
    }

    /** Multas pendentes somadas por leitor. */
    public Map<Leitor, Double> relatorioMultasPendentes() {
        // TODO: Map leitor -> total de multas pendentes (LinkedHashMap)
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.relatorioMultasPendentes");
    }

    // ------------------------------------------------------------ consultas

    public List<Emprestimo> emprestimosAbertos() {
        // TODO: empréstimos sem data de devolução
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.emprestimosAbertos");
    }

    public List<Emprestimo> emprestimosAtrasados() {
        // TODO: empréstimos abertos com atraso
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.emprestimosAtrasados");
    }

    /** Histórico: empréstimos já encerrados. */
    public List<Emprestimo> historico() {
        // TODO: empréstimos já encerrados
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.historico");
    }

    public List<Emprestimo> emprestimosAbertosDe(Leitor leitor) {
        // TODO: empréstimos abertos do leitor
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.emprestimosAbertosDe");
    }

    private Emprestimo emprestimoAbertoDe(Material material) {
        // TODO: empréstimo aberto deste material (ou null)
        throw new UnsupportedOperationException("TODO: implementar Biblioteca.emprestimoAbertoDe");
    }

    public List<Material> getMateriais() {
        return Collections.unmodifiableList(materiais);
    }

    public List<Leitor> getLeitores() {
        return Collections.unmodifiableList(leitores);
    }
}
