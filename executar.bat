@echo off
rem Compila e executa (Windows). Precisa do JDK 17+ e do .jar do SQLite na pasta lib.
if not exist bin mkdir bin
dir /s /b src\*.java > fontes.txt
javac -encoding UTF-8 -cp "lib/*" -d bin @fontes.txt
if errorlevel 1 goto fim
java -cp "bin;lib/*" br.ifma.biblioteca.Main
:fim
del fontes.txt
