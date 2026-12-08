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
        this.biblioteca = biblioteca;
        setLayout(new BorderLayout(6, 6));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JButton btnMultas = new JButton("Multas pendentes por leitor");
        JButton btnResumo = new JButton("Resumo do acervo");
        btnMultas.addActionListener(e -> gerarMultas());
        btnResumo.addActionListener(e -> gerarResumo());
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT));
        barra.add(btnMultas);
        barra.add(btnResumo);

        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        add(barra, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);
        gerarMultas();
    }

    private void gerarMultas() {
        StringBuilder sb = new StringBuilder("MULTAS PENDENTES POR LEITOR\n");
        sb.append("---------------------------------------------\n");
        Map<Leitor, Double> mapa = biblioteca.relatorioMultasPendentes();
        double total = 0;
        for (Map.Entry<Leitor, Double> e : mapa.entrySet()) {
            sb.append(String.format("%-30s R$ %8.2f%n", e.getKey().getNome(), e.getValue()));
            total += e.getValue();
        }
        if (mapa.isEmpty()) {
            sb.append("Nenhuma multa pendente.\n");
        } else {
            sb.append("---------------------------------------------\n");
            sb.append(String.format("%-30s R$ %8.2f%n", "TOTAL", total));
        }
        area.setText(sb.toString());
    }

    private void gerarResumo() {
        int disponiveis = 0;
        int emprestados = 0;
        int local = 0;
        for (Material m : biblioteca.getMateriais()) {
            if (!m.podeEmprestar()) {
                local++;
            } else if (m.isDisponivel()) {
                disponiveis++;
            } else {
                emprestados++;
            }
        }
        area.setText("RESUMO DO ACERVO\n---------------------------------------------\n"
                + "Total de materiais:        " + biblioteca.getMateriais().size() + "\n"
                + "Disponíveis:               " + disponiveis + "\n"
                + "Emprestados:               " + emprestados + "\n"
                + "Somente consulta local:    " + local + "\n"
                + "Leitores cadastrados:      " + biblioteca.getLeitores().size() + "\n"
                + "Empréstimos em aberto:     " + biblioteca.emprestimosAbertos().size() + "\n"
                + "Empréstimos atrasados:     " + biblioteca.emprestimosAtrasados().size() + "\n"
                + "Empréstimos encerrados:    " + biblioteca.historico().size() + "\n");
    }

    @Override
    public void atualizar() {
        gerarMultas();
    }
}
