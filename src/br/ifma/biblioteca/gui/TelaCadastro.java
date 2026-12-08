package br.ifma.biblioteca.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import br.ifma.biblioteca.excecoes.BibliotecaException;
import br.ifma.biblioteca.modelo.*;
import br.ifma.biblioteca.servico.Biblioteca;

/** Cadastro, alteração e remoção de materiais; cadastro de leitores. */
public class TelaCadastro extends JPanel implements Atualizavel {

    private final Biblioteca biblioteca;

    // materiais
    private final JComboBox<String> cmbTipo =
            new JComboBox<>(new String[] {"Livro", "Revista", "Jornal", "DVD", "Audiolivro"});
    private final JTextField txtTitulo = new JTextField();
    private final JTextField txtAutor = new JTextField();
    private final JTextField txtAssunto = new JTextField();
    private final JLabel lblEspecifico = new JLabel("ISBN:");
    private final JTextField txtEspecifico = new JTextField();
    private final JCheckBox chkRaro = new JCheckBox("Obra rara (somente consulta local)");
    private final JTable tabMateriais =
            Tabelas.criar("Código", "Tipo", "Título", "Autor", "Assunto", "Situação");

    // leitores
    private final JComboBox<String> cmbPerfil =
            new JComboBox<>(new String[] {"Estudante", "Professor", "Público geral"});
    private final JTextField txtNome = new JTextField();
    private final JTextField txtDocumento = new JTextField();
    private final JTextField txtEmail = new JTextField();
    private final JTable tabLeitores =
            Tabelas.criar("Código", "Perfil", "Nome", "Documento", "E-mail", "Limite de empréstimos");

    public TelaCadastro(Biblioteca biblioteca) {
    this.biblioteca = biblioteca;
    setLayout(new BorderLayout());
    JTabbedPane abas = new JTabbedPane();

    abas.addTab("Materiais", montarMateriais());
    abas.addTab("Leitores", montarLeitores());
    add(abas, BorderLayout.CENTER);

    cmbTipo.addActionListener(e -> ajustarCampoEspecifico());
    ajustarCampoEspecifico();
    atualizar();
}
    private JPanel montarMateriais() {
    JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
    form.setBorder(BorderFactory.createTitledBorder("Dados do material"));

    form.add(new JLabel("Tipo:"));
    form.add(cmbTipo);

    form.add(new JLabel("Título:"));
    form.add(txtTitulo);

    form.add(new JLabel("Autor:"));
    form.add(txtAutor);

    form.add(new JLabel("Assunto:"));
    form.add(txtAssunto);

    form.add(lblEspecifico);
    form.add(txtEspecifico);

    form.add(new JLabel(""));
    form.add(chkRaro);

    JButton btnCadastrar = new JButton("Cadastrar");
    JButton btnAlterar = new JButton("Alterar selecionado");
    JButton btnRemover = new JButton("Remover selecionado");
    JButton btnLimpar = new JButton("Limpar campos");

    btnCadastrar.addActionListener(e -> cadastrarMaterial());
    btnAlterar.addActionListener(e -> alterarMaterial());
    btnRemover.addActionListener(e -> removerMaterial());
    btnLimpar.addActionListener(e -> limparMaterial());

    JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
    botoes.add(btnCadastrar);
    botoes.add(btnAlterar);
    botoes.add(btnRemover);
    botoes.add(btnLimpar);

    JPanel topo = new JPanel(new BorderLayout());
    topo.add(form, BorderLayout.CENTER);
    topo.add(botoes, BorderLayout.SOUTH);

    tabMateriais.getSelectionModel().addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting()) {
            carregarSelecionado();
        }
    });

    JPanel painel = new JPanel(new BorderLayout(6, 6));
    painel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
    painel.add(topo, BorderLayout.NORTH);
    painel.add(new JScrollPane(tabMateriais), BorderLayout.CENTER);

    return painel;
}

   private JPanel montarLeitores() {
    JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
    form.setBorder(BorderFactory.createTitledBorder("Dados do leitor"));

    form.add(new JLabel("Perfil:"));
    form.add(cmbPerfil);

    form.add(new JLabel("Nome:"));
    form.add(txtNome);

    form.add(new JLabel("Documento:"));
    form.add(txtDocumento);

    form.add(new JLabel("E-mail (opcional):"));
    form.add(txtEmail);

    JButton btnCadastrar = new JButton("Cadastrar leitor");
    btnCadastrar.addActionListener(e -> cadastrarLeitor());

    JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
    botoes.add(btnCadastrar);

    JPanel topo = new JPanel(new BorderLayout());
    topo.add(form, BorderLayout.CENTER);
    topo.add(botoes, BorderLayout.SOUTH);

    JPanel painel = new JPanel(new BorderLayout(6, 6));
    painel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
    painel.add(topo, BorderLayout.NORTH);
    painel.add(new JScrollPane(tabLeitores), BorderLayout.CENTER);

    return painel;
}

    private void ajustarCampoEspecifico() {
    String tipo = (String) cmbTipo.getSelectedItem();

    lblEspecifico.setText(switch (tipo) {
        case "Livro" -> "ISBN:";
        case "Revista" -> "Edição (número):";
        case "Jornal" -> "Data da edição (dd/mm/aaaa):";
        case "DVD" -> "Duração (minutos):";
        default -> "Narrador:";
    });

    chkRaro.setVisible("Livro".equals(tipo));
}

    private void cadastrarMaterial() {
    try {
        String t = txtTitulo.getText();
        String a = txtAutor.getText();
        String s = txtAssunto.getText();
        String esp = txtEspecifico.getText();

        Material m = switch ((String) cmbTipo.getSelectedItem()) {
            case "Livro" -> new Livro(0, t, a, s, esp, chkRaro.isSelected());
            case "Revista" -> new Revista(0, t, a, s, Integer.parseInt(esp.trim()));
            case "Jornal" -> new Jornal(0, t, a, s, Datas.ler(esp));
            case "DVD" -> new DVD(0, t, a, s, Integer.parseInt(esp.trim()));
            default -> new Audiolivro(0, t, a, s, esp);
        };

        biblioteca.cadastrarMaterial(m);

        Mensagens.info(this, "Material cadastrado com o código " + m.getId() + ".");
        limparMaterial();
        atualizar();

    } catch (BibliotecaException | NumberFormatException ex) {
        Mensagens.erro(this, ex);
    }
}

    private int codigoSelecionado() throws BibliotecaException {
    int linha = tabMateriais.getSelectedRow();

    if (linha < 0) {
        throw new br.ifma.biblioteca.excecoes.DadosInvalidosException(
                "Selecione um material na tabela.");
    }

    return (Integer) tabMateriais.getValueAt(linha, 0);
}

   private void alterarMaterial() {
    try {
        biblioteca.alterarMaterial(
                codigoSelecionado(),
                txtTitulo.getText(),
                txtAutor.getText(),
                txtAssunto.getText()
        );

        Mensagens.info(this, "Material alterado.");
        atualizar();

    } catch (BibliotecaException ex) {
        Mensagens.erro(this, ex);
    }
}

   private void removerMaterial() {
    try {
        int codigo = codigoSelecionado();

        int resp = JOptionPane.showConfirmDialog(
                this,
                "Remover o material selecionado?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
        );

        if (resp == JOptionPane.YES_OPTION) {
            biblioteca.removerMaterial(codigo);
            limparMaterial();
            atualizar();
        }

    } catch (BibliotecaException ex) {
        Mensagens.erro(this, ex);
    }
}

    private void carregarSelecionado() {
    int linha = tabMateriais.getSelectedRow();

    if (linha >= 0) {
        txtTitulo.setText((String) tabMateriais.getValueAt(linha, 2));
        txtAutor.setText((String) tabMateriais.getValueAt(linha, 3));
        txtAssunto.setText((String) tabMateriais.getValueAt(linha, 4));
    }
}

    private void limparMaterial() {
    txtTitulo.setText("");
    txtAutor.setText("");
    txtAssunto.setText("");
    txtEspecifico.setText("");
    chkRaro.setSelected(false);
    tabMateriais.clearSelection();
}

    private void cadastrarLeitor() {
    try {
        String n = txtNome.getText();
        String d = txtDocumento.getText();
        String em = txtEmail.getText();

        Leitor l = switch ((String) cmbPerfil.getSelectedItem()) {
            case "Estudante" -> new Estudante(0, n, d, em);
            case "Professor" -> new Professor(0, n, d, em);
            default -> new PublicoGeral(0, n, d, em);
        };

        biblioteca.cadastrarLeitor(l);

        Mensagens.info(this, "Leitor cadastrado com o código " + l.getId() + ".");

        txtNome.setText("");
        txtDocumento.setText("");
        txtEmail.setText("");

        atualizar();

    } catch (BibliotecaException ex) {
        Mensagens.erro(this, ex);
    }
}

    @Override
public void atualizar() {
    Tabelas.preencherMateriais(
            tabMateriais,
            biblioteca.getMateriais(),
            true
    );

    var modelo = Tabelas.modelo(tabLeitores);
    modelo.setRowCount(0);

    for (Leitor l : biblioteca.getLeitores()) {
        modelo.addRow(new Object[] {
            l.getId(),
            l.getClass().getSimpleName(),
            l.getNome(),
            l.getDocumento(),
            l.getEmail(),
            l.limiteEmprestimos()
        });
    }
}
}
