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

    private final JComboBox<Material> cmbMaterial = criarCombo(TelaEmprestimo::textoMaterial);
    private final JComboBox<Leitor> cmbLeitor = criarCombo(Leitor::toString);
    private final JTextField txtRetirada = new JTextField(Datas.hoje(), 10);

    private final JComboBox<Emprestimo> cmbAbertos = criarCombo(TelaEmprestimo::textoEmprestimo);
    private final JTextField txtDevolucao = new JTextField(Datas.hoje(), 10);

    private final JComboBox<Material> cmbMaterialReserva = criarCombo(TelaEmprestimo::textoMaterial);
    private final JComboBox<Leitor> cmbLeitorReserva = criarCombo(Leitor::toString);

    private final JComboBox<Leitor> cmbLeitorMulta = criarCombo(Leitor::toString);

    public TelaEmprestimo(Biblioteca biblioteca) {
        // TODO: montar as seções Empréstimo, Devolução, Reserva e Multas (combos, campos de data dd/mm/aaaa e botões)
        throw new UnsupportedOperationException("TODO: implementar TelaEmprestimo.TelaEmprestimo");
    }

    private static JPanel secao(String titulo, JButton botao, Component... campos) {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaEmprestimo.secao");
    }

    private static <T> JComboBox<T> criarCombo(Function<T, String> texto) {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaEmprestimo.criarCombo");
    }

    private static <T> void preencher(JComboBox<T> cmb, List<T> itens) {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaEmprestimo.preencher");
    }

    private static String textoMaterial(Material m) {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaEmprestimo.textoMaterial");
    }

    private static String textoEmprestimo(Emprestimo e) {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaEmprestimo.textoEmprestimo");
    }

    private void emprestar() {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaEmprestimo.emprestar");
    }

    private void devolver() {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaEmprestimo.devolver");
    }

    private void reservar() {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaEmprestimo.reservar");
    }

    private void quitar() {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaEmprestimo.quitar");
    }

    @Override
    public void atualizar() {
        // TODO: recarregar combos e tabelas a partir de biblioteca
        throw new UnsupportedOperationException("TODO: implementar TelaEmprestimo.atualizar");
    }
}
