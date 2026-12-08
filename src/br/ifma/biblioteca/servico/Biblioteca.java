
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

    public Biblioteca(Persistivel<Material> materialDAO, Persistivel<Leitor> leitorDAO,
                      Persistivel<Emprestimo> emprestimoDAO, Persistivel<Reserva> reservaDAO)
            throws PersistenciaException {

        this.materialDAO = materialDAO;
        this.leitorDAO = leitorDAO;
        this.emprestimoDAO = emprestimoDAO;
        this.reservaDAO = reservaDAO;

        this.materiais = new ArrayList<>(materialDAO.buscarTodos());
        this.leitores = new ArrayList<>(leitorDAO.buscarTodos());
        this.emprestimos = new ArrayList<>(emprestimoDAO.buscarTodos());
        this.reservas = new ArrayList<>(reservaDAO.buscarTodos());
    }

    public static Biblioteca comSQLite() throws PersistenciaException {

        MaterialDAO materialDAO = new MaterialDAO();
        LeitorDAO leitorDAO = new LeitorDAO();

        EmprestimoDAO emprestimoDAO =
                new EmprestimoDAO(materialDAO, leitorDAO);

        ReservaDAO reservaDAO =
                new ReservaDAO(materialDAO, leitorDAO);

        return new Biblioteca(
                materialDAO,
                leitorDAO,
                emprestimoDAO,
                reservaDAO
        );
    }

    // ACERVO

    public void cadastrarMaterial(Material material) throws BibliotecaException {

        if (material == null) {
            throw new DadosInvalidosException("Informe um material para cadastrar.");
        }

        materialDAO.salvar(material);
        materiais.add(material);
    }

    public void alterarMaterial(int id, String titulo, String autor, String assunto)
            throws BibliotecaException {

        Material material = buscarMaterial(id);

        material.setTitulo(titulo);
        material.setAutor(autor);
        material.setAssunto(assunto);

        materialDAO.salvar(material);
    }

    public void removerMaterial(int id) throws BibliotecaException {

        Material material = buscarMaterial(id);

        for (Emprestimo e : emprestimos) {
            if (e.getMaterial().getId() == id) {
                throw new MaterialIndisponivelException(
                        "Não é possível remover um material que possui histórico de empréstimos."
                );
            }
        }

        List<Reserva> reservasDoMaterial = filaDe(material);

        for (Reserva reserva : reservasDoMaterial) {
            reservaDAO.remover(reserva.getId());
            reservas.remove(reserva);
        }

        materialDAO.remover(id);
        materiais.remove(material);
    }

    public Material buscarMaterial(int id) throws DadosInvalidosException {

        for (Material material : materiais) {
            if (material.getId() == id) {
                return material;
            }
        }

        throw new DadosInvalidosException(
                "Material não encontrado: código " + id + "."
        );
    }

    public List<Material> pesquisar(String termo) throws DadosInvalidosException {

        if (termo == null || termo.trim().isEmpty()) {
            throw new DadosInvalidosException("Informe um termo para pesquisar.");
        }

        String busca = termo.trim().toLowerCase();
        List<Material> encontrados = new ArrayList<>();

        for (Material material : materiais) {

            boolean encontrou =
                    material.getTitulo().toLowerCase().contains(busca)
                    || material.getAutor().toLowerCase().contains(busca)
                    || material.getAssunto().toLowerCase().contains(busca);

            if (encontrou) {
                encontrados.add(material);
            }
        }

        return encontrados;
    }

    // LEITORES

    public void cadastrarLeitor(Leitor leitor) throws BibliotecaException {

        if (leitor == null) {
            throw new DadosInvalidosException("Informe um leitor para cadastrar.");
        }

        leitorDAO.salvar(leitor);
        leitores.add(leitor);
    }

    public Leitor buscarLeitor(int id) throws DadosInvalidosException {

        for (Leitor leitor : leitores) {
            if (leitor.getId() == id) {
                return leitor;
            }
        }

        throw new DadosInvalidosException(
                "Leitor não encontrado: código " + id + "."
        );
    }

    // EMPRÉSTIMOS E DEVOLUÇÕES

    public Emprestimo emprestar(Material material, Leitor leitor, LocalDate retirada)
            throws BibliotecaException {

        if (material == null || leitor == null) {
            throw new DadosInvalidosException("Informe o material e o leitor.");
        }

        if (!material.podeEmprestar()) {
            throw new ConsultaLocalException(
                    "Este material só pode ser consultado no local."
            );
        }

        if (!material.isDisponivel() || emprestimoAbertoDe(material) != null) {
            throw new MaterialIndisponivelException(
                    "Este material já está emprestado."
            );
        }

        double valorMulta = multaPendente(leitor);

        if (valorMulta > 0) {
            throw new LeitorComMultaException(
                leitor.getNome() + " tem multa pendente de R$ "
                + String.format("%.2f", valorMulta) + "."
    );
}

        if (emprestimosAbertosDe(leitor).size() >= leitor.limiteEmprestimos()) {
            throw new LimiteEmprestimosException(
                    "O leitor atingiu o limite de empréstimos."
            );
        }

        List<Reserva> fila = filaDe(material);

        if (!fila.isEmpty()
                && fila.get(0).getLeitor().getId() != leitor.getId()) {

            throw new MaterialIndisponivelException(
                    "Este material está reservado para "
                    + fila.get(0).getLeitor().getNome() + "."
            );
        }

        Emprestimo emprestimo =
                new Emprestimo(0, material, leitor, retirada);

        emprestimoDAO.salvar(emprestimo);
        emprestimos.add(emprestimo);

        material.setDisponivel(false);
        materialDAO.salvar(material);

        if (!fila.isEmpty()) {
            Reserva reservaAtendida = fila.get(0);

            reservaDAO.remover(reservaAtendida.getId());
            reservas.remove(reservaAtendida);
        }

        return emprestimo;
    }

    public Multa devolver(Material material, LocalDate dataDevolucao)
            throws BibliotecaException {

        if (material == null) {
            throw new DadosInvalidosException(
                    "Informe o material a ser devolvido."
            );
        }

        Emprestimo emprestimo = emprestimoAbertoDe(material);

        if (emprestimo == null) {
            throw new MaterialIndisponivelException(
                    "Não existe empréstimo aberto para este material."
            );
        }

        Multa multa = emprestimo.registrarDevolucao(dataDevolucao);

        emprestimoDAO.salvar(emprestimo);

        material.setDisponivel(true);
        materialDAO.salvar(material);

        ultimaReservaAvisada = null;

        for (Reserva reserva : filaDe(material)) {

            if (!reserva.isAvisada()) {

                reserva.marcarComoAvisada();
                reservaDAO.salvar(reserva);

                ultimaReservaAvisada = reserva;
                break;
            }
        }

        return multa;
    }

    // RESERVAS

    public Reserva reservar(Material material, Leitor leitor)
            throws BibliotecaException {

        if (material == null || leitor == null) {
            throw new DadosInvalidosException(
                    "Informe o material e o leitor para reservar."
            );
        }

        if (!material.podeReservar()) {
            throw new DadosInvalidosException(
                    "Este material não pode ser reservado."
            );
        }

        if (emprestimoAbertoDe(material) == null) {
            throw new DadosInvalidosException(
                    "Só é possível reservar um material emprestado."
            );
        }

        for (Reserva reserva : filaDe(material)) {

            if (reserva.getLeitor().getId() == leitor.getId()) {
                throw new DadosInvalidosException(
                        "Este leitor já está na fila de reservas."
                );
            }
        }

        Reserva reserva = new Reserva(
                0, material, leitor, LocalDate.now()
        );

        reservaDAO.salvar(reserva);
        reservas.add(reserva);

        return reserva;
    }

    public List<Reserva> filaDe(Material material) {

        List<Reserva> fila = new ArrayList<>();

        if (material == null) {
            return fila;
        }

        for (Reserva reserva : reservas) {

            if (reserva.getMaterial().getId() == material.getId()) {
                fila.add(reserva);
            }
        }

        return fila;
    }

    public Reserva getUltimaReservaAvisada() {
        return ultimaReservaAvisada;
    }

    // MULTAS

    public double multaPendente(Leitor leitor) {

        if (leitor == null) {
            return 0.0;
        }

        double total = 0.0;

        for (Emprestimo emprestimo : emprestimos) {

            Multa multa = emprestimo.getMulta();

            if (emprestimo.getLeitor().getId() == leitor.getId()
                    && multa != null && !multa.isPaga()) {

                total += multa.getValor();
            }
        }

        return total;
    }

    public double quitarMultas(Leitor leitor) throws BibliotecaException {

        if (leitor == null) {
            throw new DadosInvalidosException(
                    "Informe o leitor para quitar as multas."
            );
        }

        double total = 0.0;

        for (Emprestimo emprestimo : emprestimos) {

            Multa multa = emprestimo.getMulta();

            if (emprestimo.getLeitor().getId() == leitor.getId()
                    && multa != null && !multa.isPaga()) {

                total += multa.getValor();

                multa.quitar();
                emprestimoDAO.salvar(emprestimo);
            }
        }

        if (total == 0.0) {
            throw new DadosInvalidosException(
                    "Este leitor não possui multas pendentes."
            );
        }

        return total;
    }

    public Map<Leitor, Double> relatorioMultasPendentes() {

        Map<Leitor, Double> relatorio = new LinkedHashMap<>();

        for (Leitor leitor : leitores) {

            double total = multaPendente(leitor);

            if (total > 0) {
                relatorio.put(leitor, total);
            }
        }

        return relatorio;
    }

    // CONSULTAS

    public List<Emprestimo> emprestimosAbertos() {

        List<Emprestimo> abertos = new ArrayList<>();

        for (Emprestimo emprestimo : emprestimos) {

            if (emprestimo.estaAberto()) {
                abertos.add(emprestimo);
            }
        }

        return abertos;
    }

    public List<Emprestimo> emprestimosAtrasados() {

        List<Emprestimo> atrasados = new ArrayList<>();

        for (Emprestimo emprestimo : emprestimos) {

            if (emprestimo.estaAberto() && emprestimo.estaAtrasado()) {
                atrasados.add(emprestimo);
            }
        }

        return atrasados;
    }

    public List<Emprestimo> historico() {

        List<Emprestimo> encerrados = new ArrayList<>();

        for (Emprestimo emprestimo : emprestimos) {

            if (!emprestimo.estaAberto()) {
                encerrados.add(emprestimo);
            }
        }

        return encerrados;
    }

    public List<Emprestimo> emprestimosAbertosDe(Leitor leitor) {

        List<Emprestimo> abertos = new ArrayList<>();

        if (leitor == null) {
            return abertos;
        }

        for (Emprestimo emprestimo : emprestimos) {

            if (emprestimo.estaAberto()
                    && emprestimo.getLeitor().getId() == leitor.getId()) {

                abertos.add(emprestimo);
            }
        }

        return abertos;
    }

    private Emprestimo emprestimoAbertoDe(Material material) {

        if (material == null) {
            return null;
        }

        for (Emprestimo emprestimo : emprestimos) {

            if (emprestimo.estaAberto()
                    && emprestimo.getMaterial().getId() == material.getId()) {

                return emprestimo;
            }
        }

        return null;
    }

    // GETTERS

    public List<Material> getMateriais() {
        return Collections.unmodifiableList(materiais);
    }

    public List<Leitor> getLeitores() {
        return Collections.unmodifiableList(leitores);
    }
}
