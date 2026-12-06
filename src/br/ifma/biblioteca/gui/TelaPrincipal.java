package br.ifma.biblioteca.gui;

import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;

import br.ifma.biblioteca.servico.Biblioteca;

/** Janela principal: uma aba para cada tela do sistema. */
public class TelaPrincipal extends JFrame {

    public TelaPrincipal(Biblioteca biblioteca) {
        super("Biblioteca Comunitária de Grajaú");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 640));

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Cadastro", new TelaCadastro(biblioteca));
        abas.addTab("Empréstimo / Devolução", new TelaEmprestimo(biblioteca));
        abas.addTab("Consulta", new TelaConsulta(biblioteca));
        abas.addTab("Relatórios", new TelaRelatorios(biblioteca));
        abas.addChangeListener(e -> {
            if (abas.getSelectedComponent() instanceof Atualizavel a) {
                a.atualizar();
            }
        });
        add(abas);
        pack();
        setLocationRelativeTo(null);
    }
}
