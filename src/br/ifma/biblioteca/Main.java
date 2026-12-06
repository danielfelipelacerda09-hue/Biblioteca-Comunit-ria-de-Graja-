package br.ifma.biblioteca;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import br.ifma.biblioteca.excecoes.PersistenciaException;
import br.ifma.biblioteca.gui.TelaPrincipal;
import br.ifma.biblioteca.servico.Biblioteca;

/** Ponto de entrada do sistema. */
public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignorada) {
            // usa o visual padrão do Swing
        }
        SwingUtilities.invokeLater(() -> {
            try {
                Biblioteca biblioteca = Biblioteca.comSQLite();
                new TelaPrincipal(biblioteca).setVisible(true);
            } catch (PersistenciaException e) {
                JOptionPane.showMessageDialog(null, e.getMessage(),
                        "Não foi possível abrir os dados", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
