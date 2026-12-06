package br.ifma.biblioteca.gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.FlowLayout;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import br.ifma.biblioteca.modelo.Leitor;
import br.ifma.biblioteca.modelo.Material;
import br.ifma.biblioteca.servico.Biblioteca;

/** Relatórios para a coordenação. */
public class TelaRelatorios extends JPanel implements Atualizavel {

    private final Biblioteca biblioteca;
    private final JTextArea area = new JTextArea();

    public TelaRelatorios(Biblioteca biblioteca) {
        // TODO: montar os botões e a área de texto dos relatórios
        throw new UnsupportedOperationException("TODO: implementar TelaRelatorios.TelaRelatorios");
    }

    private void gerarMultas() {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaRelatorios.gerarMultas");
    }

    private void gerarResumo() {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaRelatorios.gerarResumo");
    }

    @Override
    public void atualizar() {
        // TODO: recarregar combos e tabelas a partir de biblioteca
        throw new UnsupportedOperationException("TODO: implementar TelaRelatorios.atualizar");
    }
}
