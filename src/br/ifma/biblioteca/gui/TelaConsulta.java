package br.ifma.biblioteca.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;
import br.ifma.biblioteca.modelo.Material;
import br.ifma.biblioteca.servico.Biblioteca;

/** Pesquisa de materiais e listas de empréstimos. */
public class TelaConsulta extends JPanel implements Atualizavel {

    private final Biblioteca biblioteca;
    private final JTextField txtBusca = new JTextField(25);
    private final JTable tabMateriais =
            Tabelas.criar("Tipo", "Título", "Autor", "Assunto", "Situação");
    private final JComboBox<String> cmbLista = new JComboBox<>(new String[] {
            "Empréstimos em aberto", "Empréstimos atrasados", "Histórico (encerrados)"});
    private final JTable tabEmprestimos = Tabelas.criar(
            "Material", "Leitor", "Retirada", "Prevista", "Devolução", "Dias de atraso", "Multa");

    public TelaConsulta(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
        setLayout(new java.awt.GridLayout(2, 1, 6, 6));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JButton btnPesquisar = new JButton("Pesquisar");
        btnPesquisar.addActionListener(e -> pesquisar());
        txtBusca.addActionListener(e -> pesquisar());
        JPanel barra1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        barra1.add(new JLabel("Título, autor ou assunto:"));
        barra1.add(txtBusca);
        barra1.add(btnPesquisar);
        JPanel p1 = new JPanel(new BorderLayout());
        p1.setBorder(BorderFactory.createTitledBorder("Pesquisa no acervo"));
        p1.add(barra1, BorderLayout.NORTH);
        p1.add(new JScrollPane(tabMateriais), BorderLayout.CENTER);

        JButton btnListar = new JButton("Listar");
        btnListar.addActionListener(e -> listar());
        JPanel barra2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        barra2.add(cmbLista);
        barra2.add(btnListar);
        JPanel p2 = new JPanel(new BorderLayout());
        p2.setBorder(BorderFactory.createTitledBorder("Empréstimos"));
        p2.add(barra2, BorderLayout.NORTH);
        p2.add(new JScrollPane(tabEmprestimos), BorderLayout.CENTER);

        add(p1);
        add(p2);
        listar();
    }

    private void pesquisar() {
        try {
            List<Material> achados = biblioteca.pesquisar(txtBusca.getText());
            Tabelas.preencherMateriais(tabMateriais, achados, false);
            if (achados.isEmpty()) {
                Mensagens.info(this, "Nenhum material encontrado para \"" + txtBusca.getText().trim() + "\".");
            }
        } catch (DadosInvalidosException ex) {
            Mensagens.erro(this, ex);
        }
    }

    private void listar() {
        switch (cmbLista.getSelectedIndex()) {
            case 0 -> Tabelas.preencherEmprestimos(tabEmprestimos, biblioteca.emprestimosAbertos());
            case 1 -> Tabelas.preencherEmprestimos(tabEmprestimos, biblioteca.emprestimosAtrasados());
            default -> Tabelas.preencherEmprestimos(tabEmprestimos, biblioteca.historico());
        }
    }

    @Override
    public void atualizar() {
        listar();
        if (tabMateriais.getRowCount() > 0 && !txtBusca.getText().isBlank()) {
            try {
                Tabelas.preencherMateriais(tabMateriais, biblioteca.pesquisar(txtBusca.getText()), false);
            } catch (DadosInvalidosException ignorada) {
                // busca vazia: nada a atualizar
            }
        }
    }
}
