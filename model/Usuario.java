package model;

import dao.BancoDeDados;

public class Usuario {
    private int id;
    private String tipo;

    private String login;//nome
    private String senha;

    private static int contadorGeral = 1;

    public Usuario(String login, String senha, String tipo) {
        this.login = login;
        this.senha = senha;
        this.tipo = tipo;
        this.id = contadorGeral++;
    }

    public int getId() { return id; }
    public String getTipo() { return tipo; }
    public String getLogin() { return login; }
    public String getSenha() { return senha; }

    public void registrarEmprestimo(Livro livro){
        try {
            livro.emprestar();

            if (this instanceof Leitor) {
                Emprestimo novoEmprestimo = new Emprestimo((Leitor) this, livro);
                BancoDeDados.adicionarEmprestimo(novoEmprestimo);
                ((Leitor) this).adicionarLivro(livro);
            }

            System.out.println("Empréstimo registrado para: " + this.login);

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public void registrarDevolucao(Livro livro) {
        try {
            livro.devolver();
            //System.out.println("Devolução registrada para: " + this.getLogin());

            if (this instanceof Leitor) {
                Leitor leitorAtual = (Leitor) this;
                leitorAtual.removerLivro(livro);

                Emprestimo contrato = dao.BancoDeDados.buscarEmprestimoAtivo(leitorAtual, livro);
                if(contrato != null){
                    contrato.finalizarEmprestimo();
                    double multa = contrato.calcularMulta();

                    if(multa > 0){
                        System.out.println("Devolução com atraso, multado em: " + multa);
                    } else {
                        System.out.println("Devolução realizada no prazo. Obrigado!");
                    }
                }

            }

        } catch (Exception e) {
            System.out.println("Erro na devolução: " + e.getMessage());
        }
    }
}
