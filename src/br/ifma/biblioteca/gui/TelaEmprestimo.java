package br.ifma.biblioteca.gui;

import java.awt.Component;
import java.awt.FlowLayout;
import java.util.List;
import java.util.function.Function;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JTextField;

import br.ifma.biblioteca.excecoes.BibliotecaException;
import br.ifma.biblioteca.excecoes.DadosInvalidosException;
import br.ifma.biblioteca.modelo.Emprestimo;
import br.ifma.biblioteca.modelo.Leitor;
import br.ifma.biblioteca.modelo.Material;
import br.ifma.biblioteca.modelo.Multa;
import br.ifma.biblioteca.modelo.Reserva;
import br.ifma.biblioteca.servico.Biblioteca;

/** Empréstimo, devolução, reserva e quitação de multas. */
public class TelaEmprestimo extends JPanel implements Atualizavel {

    private final Biblioteca biblioteca;

    private final JComboBox<Material> cmbMaterial =
            criarCombo(TelaEmprestimo::textoMaterial);

    private final JComboBox<Leitor> cmbLeitor =
            criarCombo(Leitor::toString);

    private final JTextField txtRetirada =
            new JTextField(Datas.hoje(), 10);

    private final JComboBox<Emprestimo> cmbAbertos =
            criarCombo(TelaEmprestimo::textoEmprestimo);

    private final JTextField txtDevolucao =
            new JTextField(Datas.hoje(), 10);

    private final JComboBox<Material> cmbMaterialReserva =
            criarCombo(TelaEmprestimo::textoMaterial);

    private final JComboBox<Leitor> cmbLeitorReserva =
            criarCombo(Leitor::toString);

    private final JComboBox<Leitor> cmbLeitorMulta =
            criarCombo(Leitor::toString);

    public TelaEmprestimo(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JButton btnEmprestar = new JButton("Registrar empréstimo");
        btnEmprestar.addActionListener(e -> emprestar());

        add(secao("Empréstimo", btnEmprestar,
                new JLabel("Material:"), cmbMaterial,
                new JLabel("Leitor:"), cmbLeitor,
                new JLabel("Data de retirada:"), txtRetirada));

        JButton btnDevolver = new JButton("Registrar devolução");
        btnDevolver.addActionListener(e -> devolver());

        add(secao("Devolução", btnDevolver,
                new JLabel("Empréstimo em aberto:"), cmbAbertos,
                new JLabel("Data da devolução:"), txtDevolucao));

        JButton btnReservar = new JButton("Reservar");
        btnReservar.addActionListener(e -> reservar());

        add(secao("Reserva (material emprestado)", btnReservar,
                new JLabel("Material:"), cmbMaterialReserva,
                new JLabel("Leitor:"), cmbLeitorReserva));

        JButton btnQuitar = new JButton("Quitar multas do leitor");
        btnQuitar.addActionListener(e -> quitar());

        add(secao("Multas", btnQuitar,
                new JLabel("Leitor:"), cmbLeitorMulta));

        add(Box.createVerticalGlue());

        atualizar();
    }

    private static JPanel secao(String titulo, JButton botao,
            Component... campos) {

        JPanel p = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 8, 6));

        p.setBorder(BorderFactory.createTitledBorder(titulo));

        for (Component c : campos) {
            p.add(c);
        }

        p.add(botao);
        p.setAlignmentX(Component.LEFT_ALIGNMENT);

        return p;
    }

    private static <T> JComboBox<T> criarCombo(
            Function<T, String> texto) {

        JComboBox<T> cmb = new JComboBox<>();

        cmb.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista,
                    Object valor,
                    int indice,
                    boolean selecionado,
                    boolean foco) {

                super.getListCellRendererComponent(
                        lista, valor, indice, selecionado, foco);

                @SuppressWarnings("unchecked")
                T item = (T) valor;

                setText(item == null ? "" : texto.apply(item));

                return this;
            }
        });

        return cmb;
    }

    private static <T> void preencher(
            JComboBox<T> cmb, List<T> itens) {

        cmb.removeAllItems();

        for (T i : itens) {
            cmb.addItem(i);
        }
    }

    private static String textoMaterial(Material m) {
        return m.getTitulo() + " ("
                + m.getClass().getSimpleName()
                + ") - " + m.situacao();
    }

    private static String textoEmprestimo(Emprestimo e) {
        return e.getMaterial().getTitulo()
                + " - " + e.getLeitor().getNome()
                + " (devolver até "
                + Datas.formatar(e.getDataPrevista()) + ")";
    }

    private void emprestar() {
        try {
            Emprestimo e = biblioteca.emprestar(
                    (Material) cmbMaterial.getSelectedItem(),
                    (Leitor) cmbLeitor.getSelectedItem(),
                    Datas.ler(txtRetirada.getText())
            );

            Mensagens.info(this,
                    "Empréstimo registrado!\n\nMaterial: "
                    + e.getMaterial().getTitulo()
                    + "\nLeitor: " + e.getLeitor().getNome()
                    + "\nRetirada: "
                    + Datas.formatar(e.getDataRetirada())
                    + "\nDevolver até: "
                    + Datas.formatar(e.getDataPrevista()));

            atualizar();

        } catch (BibliotecaException ex) {
            Mensagens.erro(this, ex);
        }
    }

    private void devolver() {
        try {
            Emprestimo sel =
                    (Emprestimo) cmbAbertos.getSelectedItem();

            if (sel == null) {
                throw new DadosInvalidosException(
                        "Não há empréstimo selecionado.");
            }

            Multa multa = biblioteca.devolver(
                    sel.getMaterial(),
                    Datas.ler(txtDevolucao.getText())
            );

            StringBuilder msg = new StringBuilder(
                    "Devolução registrada: "
                    + sel.getMaterial().getTitulo());

            if (multa != null) {
                msg.append(String.format(
                        "%n%nATRASO de %d dia(s).%nMulta: R$ %.2f",
                        sel.diasAtraso(), multa.getValor()));
            } else {
                msg.append("\n\nDevolvido no prazo, sem multa.");
            }

            Reserva aviso = biblioteca.getUltimaReservaAvisada();

            if (aviso != null) {
                msg.append("\n\nAVISO: ")
                   .append(aviso.getLeitor().getNome())
                   .append(" reservou este material. Avise que ele já está disponível!");
            }

            Mensagens.info(this, msg.toString());

            atualizar();

        } catch (BibliotecaException ex) {
            Mensagens.erro(this, ex);
        }
    }

    private void reservar() {
        try {
            Reserva r = biblioteca.reservar(
                    (Material) cmbMaterialReserva.getSelectedItem(),
                    (Leitor) cmbLeitorReserva.getSelectedItem()
            );

            Mensagens.info(this,
                    "Reserva registrada para "
                    + r.getLeitor().getNome()
                    + ". Ele(a) será avisado(a) na devolução.");

            atualizar();

        } catch (BibliotecaException ex) {
            Mensagens.erro(this, ex);
        }
    }

    private void quitar() {
        try {
            double total = biblioteca.quitarMultas(
                    (Leitor) cmbLeitorMulta.getSelectedItem()
            );

            Mensagens.info(this,
                    String.format("Multas quitadas: R$ %.2f", total));

            atualizar();

        } catch (BibliotecaException ex) {
            Mensagens.erro(this, ex);
        }
    }

    @Override
    public void atualizar() {

        preencher(cmbMaterial, biblioteca.getMateriais());

        preencher(cmbMaterialReserva, biblioteca.getMateriais());

        preencher(cmbLeitor, biblioteca.getLeitores());

        preencher(cmbLeitorReserva, biblioteca.getLeitores());

        preencher(cmbLeitorMulta, biblioteca.getLeitores());

        preencher(cmbAbertos, biblioteca.emprestimosAbertos());
    }
}