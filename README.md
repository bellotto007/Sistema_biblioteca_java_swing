# Sistema de Biblioteca em Java Swing

Aplicação desktop em Java com interface gráfica (Swing) para gerenciar livros: cadastro, busca por código, empréstimo e devolução.

Projeto da disciplina de Programação Orientada a Objetos (IFSP).

## Funcionalidades

- Cadastrar livros (código, título e autor), com validação de código duplicado
- Buscar livro pelo código
- Realizar empréstimo (impede emprestar um livro que já está emprestado)
- Efetuar devolução (impede devolver um livro que já está disponível)

## Estrutura

```
src/
├── classes/Livro.java                 # modelo: código, título, autor e status
├── Controladores/ControlaLivros.java  # regras de negócio e lista de livros
└── forms/FormLivros.java              # tela (JFrame)
```

## Como executar

Requer JDK instalado e o NetBeans.

1. Abra a pasta do projeto no NetBeans (*File > Open Project*)
2. Execute o formulário `FormLivros` (*Run File*)

## Autor

Gabriel Bello
