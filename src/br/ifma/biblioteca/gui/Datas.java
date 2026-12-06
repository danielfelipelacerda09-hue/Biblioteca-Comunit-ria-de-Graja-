package br.ifma.biblioteca.gui;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

import br.ifma.biblioteca.excecoes.DadosInvalidosException;

/** Conversão entre texto dd/mm/aaaa e LocalDate (rejeita datas impossíveis). */
final class Datas {

    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private Datas() {
    }

    static LocalDate ler(String texto) throws DadosInvalidosException {
        try {
            return LocalDate.parse(texto == null ? "" : texto.trim(), FORMATO);
        } catch (DateTimeParseException e) {
            throw new DadosInvalidosException(
                    "Data inválida. Use o formato dd/mm/aaaa (exemplo: 05/12/2026).");
        }
    }

    static String formatar(LocalDate data) {
        return data == null ? "" : data.format(FORMATO);
    }

    static String hoje() {
        return formatar(LocalDate.now());
    }
}
