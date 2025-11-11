package view;
import java.util.Scanner;
import dao.BancoDeDados;
import model.Usuario;
import model.Administrador;
import model.Leitor;

public class Cadastro {

    public String login = "";
    public String senha = "";
    public String tipo = "";

    public void criarCadastro(){
        Scanner input = new Scanner(System.in);
        System.out.println("--- TELA DE CADASTRO ---");

        System.out.println("Cadastre seu login (ou digite '0' para voltar):");
        this.login = input.nextLine();

        if(login.equals("0")) {
            System.out.println("Voltando...:");
            return;
        }

        System.out.println("Cadastre seu senha:");
        senha = input.nextLine();

        System.out.println("Qual seu tipo de usuário?");
        System.out.println("(1) Leitor");
        System.out.println("(2) Administrador");
        String escolhaTipo = input.nextLine();

        Usuario novoUser;

        if(escolhaTipo.equals("2")){
            novoUser = new Administrador(this.login, this.senha);
        } else {
            novoUser = new Leitor(this.login, this.senha);

        }

        //Usuario novoUser = new Usuario(this.login, this.senha, this.tipo);
        BancoDeDados.salvar(novoUser);

        System.out.println("Cadastro de " + this.tipo + " realizado com sucesso!");

    }
}
