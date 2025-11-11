📚 Sistema de Biblioteca Online (Java)
Sistema de gerenciamento de biblioteca em Java (console) focado em Programação Orientada a Objetos. O projeto simula o gerenciamento de usuários (Admin/Leitor), catálogo de livros e um sistema de empréstimos com controle de data e multas.

✨ Funcionalidades
Autenticação: Cadastro e Login.

Permissões: Dois tipos de usuário (Herança de Usuario):

Administrador: Gerencia o acervo (CRUD completo de livros).

Leitor: Consulta livros, realiza empréstimos, faz devoluções e vê seu histórico.

Sistema de Empréstimo: Controla datas de devolução (prazo de 7 dias) e calcula multas automaticamente (R$ 2,00/dia).

Persistência: Dados salvos em memória (Listas Estáticas) durante a execução.

🗂️ Estrutura do Projeto (MVC)
model: Usuario, Leitor, Administrador, Livro, Emprestimo.

view: Main, Menu, Login, Cadastro, MenuLeitor, MenuAdministrador.

controller: LivroController.

dao: BancoDeDados (Simula o banco em memória).

🚀 Como Usar
Abra o projeto em uma IDE Java.

Execute Main.java.

Teste (Admin): Cadastre um Administrador (opção 2) e adicione livros ao catálogo.

Teste (Leitor): Cadastre um Leitor (opção 1), faça login, liste os livros, pegue um emprestado e depois devolva.
