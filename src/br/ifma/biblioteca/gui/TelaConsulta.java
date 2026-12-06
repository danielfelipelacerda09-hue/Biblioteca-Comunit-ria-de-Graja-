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
        // TODO: montar a pesquisa de materiais e a lista de empréstimos (abertos, atrasados, histórico)
        throw new UnsupportedOperationException("TODO: implementar TelaConsulta.TelaConsulta");
    }

    private void pesquisar() {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaConsulta.pesquisar");
    }

    private void listar() {
        // TODO: chamar o método de Biblioteca; capturar BibliotecaException e mostrar com Mensagens.erro(this, ex); em sucesso, Mensagens.info e atualizar()
        throw new UnsupportedOperationException("TODO: implementar TelaConsulta.listar");
    }

    @Override
    public void atualizar() {
        // TODO: recarregar combos e tabelas a partir de biblioteca
        throw new UnsupportedOperationException("TODO: implementar TelaConsulta.atualizar");
    }
}
