package br.ifma.biblioteca.modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;

public class Emprestimo {

    private int id;
    private Material material;
    private Leitor leitor;
    private LocalDate dataRetirada;
    private LocalDate dataPrevista;
    private LocalDate dataDevolucao;
    private Multa multa; // 0..1

    /** A data prevista é calculada pelo prazo do tipo de material. */
    public Emprestimo(int id, Material material, Leitor leitor, LocalDate dataRetirada)
            throws DadosInvalidosException {
        if (material == null || leitor == null) {
            throw new DadosInvalidosException("Empréstimo precisa de material e leitor.");
        }
        if (dataRetirada == null || dataRetirada.isAfter(LocalDate.now())) {
            throw new DadosInvalidosException("A data de retirada é inválida.");
        }
        this.id = id;
        this.material = material;
        this.leitor = leitor;
        this.dataRetirada = dataRetirada;
        this.dataPrevista = dataRetirada.plusDays(material.prazoEmprestimoDias());
    }

    public boolean estaAberto() {
        return dataDevolucao == null;
    }

    /** Em aberto: compara com hoje. Encerrado: compara com a data da devolução. */
    public boolean estaAtrasado() {
        return diasAtraso() > 0;
    }

    public int diasAtraso() {
        LocalDate referencia = (dataDevolucao != null) ? dataDevolucao : LocalDate.now();
        long dias = ChronoUnit.DAYS.between(dataPrevista, referencia);
        return (int) Math.max(0, dias);
    }

    /**
     * Encerra o empréstimo. Se houve atraso, gera a multa usando a regra
     * do tipo de material. Retorna a multa ou null se não houve atraso.
     */
    public Multa registrarDevolucao(LocalDate dataDevolucao) throws DadosInvalidosException {
        if (!estaAberto()) {
            throw new DadosInvalidosException("Este empréstimo já foi encerrado.");
        }
        if (dataDevolucao == null || dataDevolucao.isBefore(dataRetirada)) {
            throw new DadosInvalidosException("A data de devolução é inválida.");
        }
        this.dataDevolucao = dataDevolucao;
        int atraso = diasAtraso();
        if (atraso > 0) {
            this.multa = new Multa(id, material.calcularMulta(atraso));
        }
        return multa;
    }

    /** Usado pelo DAO para restaurar a devolução e a multa gravadas. */
    public void restaurarDevolucao(LocalDate dataDevolucao, Multa multa) {
        this.dataDevolucao = dataDevolucao;
        this.multa = multa;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Material getMaterial() { return material; }
    public Leitor getLeitor() { return leitor; }
    public LocalDate getDataRetirada() { return dataRetirada; }
    public LocalDate getDataPrevista() { return dataPrevista; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public Multa getMulta() { return multa; }
}
