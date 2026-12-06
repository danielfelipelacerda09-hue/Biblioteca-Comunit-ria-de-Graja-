package br.ifma.biblioteca.gui;

import java.awt.Component;

import javax.swing.JOptionPane;

/** Mensagens claras para o usuário (nunca mostra erro técnico). */
final class Mensagens {

    private Mensagens() {
    }

    static void erro(Component pai, Exception e) {
        String texto = (e instanceof NumberFormatException)
                ? "Informe um número válido nos campos numéricos."
                : e.getMessage();
        JOptionPane.showMessageDialog(pai, texto, "Atenção", JOptionPane.WARNING_MESSAGE);
    }

    static void info(Component pai, String texto) {
        JOptionPane.showMessageDialog(pai, texto, "Biblioteca", JOptionPane.INFORMATION_MESSAGE);
    }
}
