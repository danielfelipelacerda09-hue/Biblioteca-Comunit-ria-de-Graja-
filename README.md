# Biblioteca Comunitária de Grajaú
Sistema desktop desenvolvido em Java para auxiliar no gerenciamento da Biblioteca Comunitária de Grajaú.
O projeto permite organizar o acervo, cadastrar leitores e gerenciar empréstimos, devoluções, reservas e multas.

Funcionalidades

* Cadastro e gerenciamento de materiais.
* Cadastro e consulta de leitores.
* Controle de empréstimos e devoluções.
* Gerenciamento de reservas.
* Cálculo e controle de multas.
* Consulta de materiais e empréstimos.
* Emissão de relatórios.

Tecnologias

* Java
* Java Swing
* SQLite

Projeto Integrador

Disciplina: Programação Orientada a Objetos (POO)
Curso: Análise e Desenvolvimento de Sistemas
Instituição: Instituto Federal do Maranhão (IFMA) – Campus Grajaú.

Turma: ADS 2026/02
Problema: Biblioteca Comunitária de Grajaú

Requisitos

* JDK 17 ou superior.
* Driver SQLite JDBC (.jar) dentro da pasta lib/.
* VS Code com a extensão Extension Pack for Java (opcional).

Como executar

Pelo VS Code:

1. Abra a pasta do projeto.
2. Abra src/br/ifma/biblioteca/Main.java.
3. Clique em Run para executar.

Pelo terminal:

* Windows: execute executar.bat.
* Linux/Mac: execute ./executar.sh.

Na primeira execução, o arquivo biblioteca.db será criado automaticamente na pasta do projeto. Os dados permanecem salvos após fechar o sistema.

Regras do sistema

Prazos e multas por material

Material	Prazo	Multa por dia
Livro	14 dias	R$ 1,00
Revista	7 dias	R$ 0,50
DVD	3 dias	R$ 2,00
Audiolivro	7 dias	R$ 1,50
Jornal / obra rara	Somente consulta local	—

Limite de empréstimos por leitor

Perfil	Limite
Estudante	3
Professor	5
Público geral	2

Estrutura do projeto

src/br/ifma/biblioteca/
  modelo/       Classes de materiais, leitores, empréstimos,
                multas e reservas
  excecoes/     Exceções do sistema
  dao/          Acesso e persistência dos dados
  servico/      Regras de negócio da biblioteca
  gui/          Telas e interface gráfica
  Main.java     Ponto de entrada do sistema
docs/           Documentação e diagrama UML
lib/            Bibliotecas externas