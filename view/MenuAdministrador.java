package view;

import java.util.InputMismatchException;
import controller.LivroController;
import java.util.Scanner;

public class MenuAdministrador {
    private LivroController controller = new LivroController();
    public void menuAdministrador(){
        boolean logado = true;
        Scanner scan = new Scanner(System.in);

        try {
            while(logado){
                System.out.println("\n--- MENU ADMINISTRADOR ---");
                System.out.println("1. Adicionar novo livro");
                System.out.println("2. Listar todos os livros");
                System.out.println("3. Editar dados de um livro");
                System.out.println("4. Remover livro");
                System.out.println("0. Sair (Logoff)");
                int opcao = scan.nextInt();
                scan.nextLine();

                switch (opcao){
                    case 1:
                        System.out.println("--- NOVO LIVRO ---");
                        System.out.print("Título: ");
                        String titulo = scan.nextLine();
                        System.out.print("Autor: ");
                        String autor = scan.nextLine();

                        controller.cadastroLivro(titulo, autor);
                        break;
                    case 2:
                        System.out.println("--- LISTAGEM DE LIVROS ---");
                        controller.listarTodosLivros();
                        break;
                    case 3:
                        System.out.println("--- EDITAR DADO DE LIVRO ---");
                        System.out.print("Digite a id para editar o livro: ");
                        int idParaEditar = scan.nextInt();
                        scan.nextLine();

                        System.out.print("Novo Título: ");
                        String novoTitulo = scan.nextLine();

                        System.out.print("Novo Autor: ");
                        String novoAutor = scan.nextLine();

                        controller.editarLivro(idParaEditar, novoTitulo, novoAutor);
                        break;
                    case 4:
                        System.out.println("--- REMOVER DADO DE LIVRO ---");
                        System.out.print("Digite a id para remover o livro: ");
                        int idParaRemover = scan.nextInt();
                        scan.nextLine();
                        controller.excluirLivro(idParaRemover);
                        break;
                    case 0:
                        System.out.println("Fazendo logoff...");
                        logado = false;
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Erro ao tentar fazer um valor inteiro");
            scan.nextLine();
        }
    }
}
