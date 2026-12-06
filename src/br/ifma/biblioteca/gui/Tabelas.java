package br.ifma.biblioteca.gui;

import java.util.List;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import br.ifma.biblioteca.modelo.Emprestimo;
import br.ifma.biblioteca.modelo.Material;

/** Funções comuns para montar tabelas não editáveis. */
final class Tabelas {

    private Tabelas() {
    }

    static JTable criar(String... colunas) {
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };
        JTable tabela = new JTable(modelo);
        tabela.setRowHeight(22);
        tabela.getTableHeader().setReorderingAllowed(false);
        return tabela;
    }

    static DefaultTableModel modelo(JTable tabela) {
        return (DefaultTableModel) tabela.getModel();
    }

    static void preencherMateriais(JTable tabela, List<Material> materiais, boolean comId) {
        DefaultTableModel m = modelo(tabela);
        m.setRowCount(0);
        for (Material x : materiais) {
            if (comId) {
                m.addRow(new Object[] {x.getId(), x.getClass().getSimpleName(), x.getTitulo(),
                        x.getAutor(), x.getAssunto(), x.situacao()});
            } else {
                m.addRow(new Object[] {x.getClass().getSimpleName(), x.getTitulo(),
                        x.getAutor(), x.getAssunto(), x.situacao()});
            }
        }
    }

    static void preencherEmprestimos(JTable tabela, List<Emprestimo> lista) {
        DefaultTableModel m = modelo(tabela);
        m.setRowCount(0);
        for (Emprestimo e : lista) {
            m.addRow(new Object[] {e.getMaterial().getTitulo(), e.getLeitor().getNome(),
                    Datas.formatar(e.getDataRetirada()), Datas.formatar(e.getDataPrevista()),
                    e.getDataDevolucao() == null ? "-" : Datas.formatar(e.getDataDevolucao()),
                    e.diasAtraso(),
                    e.getMulta() == null ? "-" : String.format("R$ %.2f (%s)",
                            e.getMulta().getValor(), e.getMulta().isPaga() ? "paga" : "pendente")});
        }
    }
}
