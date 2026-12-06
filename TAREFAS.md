# Esqueleto do projeto — o que cada um implementa

Este projeto **compila**, mas toda a lógica foi trocada por `// TODO` + `UnsupportedOperationException`.
Procure por `TODO` (Ctrl+Shift+F no VS Code) para achar o que falta. Os comentários dizem a regra de cada método.
As regras (prazos, multas, limites) estão na tabela do `README.md`.

## Quem faz o quê

| Pessoa | Pacote | Arquivos |
|---|---|---|
| A | `modelo/` | Material, Livro, Revista, Jornal, DVD, Audiolivro, Leitor, Estudante, Professor, PublicoGeral, Emprestimo, Multa, Reserva |
| B | `dao/` | MaterialDAO, LeitorDAO, EmprestimoDAO, ReservaDAO (a `Conexao` já está pronta) |
| C | `servico/` | Biblioteca |
| D | `gui/` | TelaCadastro, TelaEmprestimo, TelaConsulta, TelaRelatorios (já prontos: TelaPrincipal, Datas, Mensagens, Tabelas) |

Cada um trabalha na sua branch (`feature/modelo`, `feature/dao`, `feature/servico`, `feature/gui`) e junta por Pull Request.

## Ordem para não ficar bloqueado

1. **A** termina o `modelo` primeiro (todo o resto depende dele). Teste: rode `TesteModelo`.
2. **C** pode começar junto, só lendo as assinaturas, e testa com `TesteBiblioteca` (usa DAOs em memória, não precisa do SQLite). O teste só passa quando A e C terminarem.
3. **B** implementa os DAOs e coloca o `.jar` do SQLite em `lib/`.
4. **D** monta as telas; só roda de verdade quando todos terminarem. Dá para ir testando uma tela por vez.
5. Todos: rodar `Main` e ensaiar o roteiro a–f do enunciado.

## Regras do grupo

- Não mude nome, tipo ou parâmetros de método de outro pacote sem avisar (os outros dependem disso).
- Antes de fazer merge: compile e rode o que existir (`TesteModelo`, `TesteBiblioteca`, `Main`).
- Não envie `bin/` nem `biblioteca.db`.
- Quem escreve a parte precisa saber explicar no seminário.
