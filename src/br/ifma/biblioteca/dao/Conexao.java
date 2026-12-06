package br.ifma.biblioteca.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import br.ifma.biblioteca.excecoes.PersistenciaException;

/** Abre a conexão com o SQLite e cria as tabelas na primeira vez. */
public final class Conexao {

    private static final String URL = "jdbc:sqlite:biblioteca.db";
    private static boolean tabelasCriadas = false;

    private Conexao() {
    }

    public static Connection abrir() throws PersistenciaException {
        try {
            Connection c = DriverManager.getConnection(URL);
            if (!tabelasCriadas) {
                criarTabelas(c);
                tabelasCriadas = true;
            }
            return c;
        } catch (SQLException e) {
            throw new PersistenciaException("Não foi possível acessar o banco de dados. "
                    + "Verifique se o driver SQLite (.jar) está na pasta lib.", e);
        }
    }

    static int ultimoId(Connection c) throws SQLException {
        try (Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT last_insert_rowid()")) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    private static void criarTabelas(Connection c) throws SQLException {
        try (Statement s = c.createStatement()) {
            s.execute("CREATE TABLE IF NOT EXISTS material ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, tipo TEXT NOT NULL, "
                    + "titulo TEXT NOT NULL, autor TEXT NOT NULL, assunto TEXT, "
                    + "disponivel INTEGER NOT NULL, isbn TEXT, raro INTEGER, edicao INTEGER, "
                    + "data_edicao TEXT, duracao INTEGER, narrador TEXT)");
            s.execute("CREATE TABLE IF NOT EXISTS leitor ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, tipo TEXT NOT NULL, "
                    + "nome TEXT NOT NULL, documento TEXT NOT NULL, email TEXT)");
            s.execute("CREATE TABLE IF NOT EXISTS emprestimo ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, material_id INTEGER NOT NULL, "
                    + "leitor_id INTEGER NOT NULL, data_retirada TEXT NOT NULL, "
                    + "data_prevista TEXT NOT NULL, data_devolucao TEXT, "
                    + "multa_valor REAL, multa_paga INTEGER)");
            s.execute("CREATE TABLE IF NOT EXISTS reserva ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, material_id INTEGER NOT NULL, "
                    + "leitor_id INTEGER NOT NULL, data_reserva TEXT NOT NULL, "
                    + "avisada INTEGER NOT NULL)");
        }
    }
}
