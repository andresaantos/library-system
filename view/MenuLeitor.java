package view;
import java.util.List;
import java.util.InputMismatchException;
import java.util.Scanner;
import model.Leitor;
import controller.LivroController;
import model.Livro;

public class MenuLeitor {
    private  Leitor leitorLogado;

    public MenuLeitor(Leitor leitor){
        this.leitorLogado = leitor;
    }

    public void exibirMenuCliente(){
        LivroController controller = new  LivroController();
        boolean logado = true;
        Scanner scan = new Scanner(System.in);

            while(logado){
                try{
                    System.out.println("\n--- ÁREA DO LEITOR ---");
                    System.out.println("1. Listar livros disponíveis");
                    System.out.println("2. Pegar livro emprestado");
                    System.out.println("3. Devolver livro");
                    System.out.println("4. Ver meus livros emprestados");
                    System.out.println("0. Sair");
                    System.out.print("Escolha uma opção: ");

                    int opcao = scan.nextInt();
                    scan.nextLine();

                    switch (opcao){
                        case 1:
                            controller.listarTodosLivros();
                            break;
                        case 2:
                            System.out.println("\n--- REALIZAR EMPRÉSTIMO ---");
                            System.out.print("Digite o ID do livro que deseja emprestar: ");
                            int idEmprestimo = scan.nextInt();
                            scan.nextLine();

                            Livro livroParaEmprestar = controller.buscarLivro(idEmprestimo);
                            if(livroParaEmprestar != null){
                                this.leitorLogado.registrarEmprestimo(livroParaEmprestar);
                            } else {
                                System.out.println("Erro: Livro não encontrado");
                            }
                            break;
                        case 3:
                            System.out.println("\n--- REALIZAR DEVOLUÇÃO ---");
                            System.out.print("Digite o ID do livro que deseja devolver: ");
                            int idDevolucao = scan.nextInt();
                            scan.nextLine();

                            Livro livroParaDevolver = controller.buscarLivro(idDevolucao);
                            if(livroParaDevolver != null){
                                this.leitorLogado.registrarDevolucao(livroParaDevolver);
                            } else {
                                System.out.println("Erro: Livro não devolvido");
                            }
                            break;
                        case 4:
                            System.out.println("\n--- MEUS LIVROS EMPRESTADOS ---");
                            List<Livro> meusLivros = this.leitorLogado.getLivrosComigo();

                            if (meusLivros.isEmpty()) {
                                System.out.println("Você não tem nenhum livro emprestado no momento.");
                            } else {
                                for (Livro l : meusLivros) {
                                    System.out.println("- " + l.titulo + " (ID: " + l.id + ")");
                                }
                            }
                            break;

                        case 0:
                            System.out.println("Fazendo logoff...");
                            logado = false;
                            break;
                        default:
                            System.out.println("Opção inválida!");
                    }
                }catch (InputMismatchException e) {
                    System.out.println("Erro ao tentar fazer um valor inteiro");
                    scan.nextLine();
                }

            }
    }
}
