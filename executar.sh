#!/bin/sh
# Compila e executa (Linux/Mac). Precisa do JDK 17+ e do .jar do SQLite na pasta lib.
mkdir -p bin
javac -encoding UTF-8 -cp "lib/*" -d bin $(find src -name "*.java") && \
java -cp "bin:lib/*" br.ifma.biblioteca.Main
