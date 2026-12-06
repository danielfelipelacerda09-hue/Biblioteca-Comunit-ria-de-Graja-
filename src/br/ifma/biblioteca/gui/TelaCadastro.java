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
        // TODO: montar abas Materiais e Leitores (formulário + botões + JTable) e ligar ao Biblioteca
        throw new UnsupportedOperationException("TODO: implementar TelaCadastro.TelaCadastro");
    }

    private JPanel montarMateriais() {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaCadastro.montarMateriais");
    }

    private JPanel montarLeitores() {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaCadastro.montarLeitores");
    }

    private void ajustarCampoEspecifico() {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaCadastro.ajustarCampoEspecifico");
    }

    private void cadastrarMaterial() {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaCadastro.cadastrarMaterial");
    }

    private int codigoSelecionado() throws BibliotecaException {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaCadastro.codigoSelecionado");
    }

    private void alterarMaterial() {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaCadastro.alterarMaterial");
    }

    private void removerMaterial() {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaCadastro.removerMaterial");
    }

    private void carregarSelecionado() {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaCadastro.carregarSelecionado");
    }

    private void limparMaterial() {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaCadastro.limparMaterial");
    }

    private void cadastrarLeitor() {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaCadastro.cadastrarLeitor");
    }

    @Override
    public void atualizar() {
        // TODO: recarregar combos e tabelas a partir de biblioteca
        throw new UnsupportedOperationException("TODO: implementar TelaCadastro.atualizar");
    }
}
