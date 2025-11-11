package view;
import java.util.Scanner;
import dao.BancoDeDados;
import model.Usuario;

public class Login {
    public void efetuandoLogin(){
        Scanner scan = new Scanner(System.in);

        System.out.println("--- TELA DE LOGIN ---");

        System.out.println("Digite seu login (ou digite '0' para voltar):");
        String login = scan.nextLine();

        if(login.equals("0")) {
            System.out.println("Voltando...:");
            return;
        }

        System.out.println("Digite sua senha:");
        String senha = scan.nextLine();

        Usuario usuarioEncontrado = BancoDeDados.buscarPorLogin(login);

        if(usuarioEncontrado != null && usuarioEncontrado.getSenha().equals(senha)){
            System.out.println("Login realizado com SUCESSO! Bem-vindo, " + usuarioEncontrado.getLogin());

            if(usuarioEncontrado.getTipo().equals("ADM")){
                MenuAdministrador menuAdmin = new MenuAdministrador();
                menuAdmin.menuAdministrador();
            } else {
                MenuLeitor menuLeitor = new MenuLeitor((model.Leitor) usuarioEncontrado);
                menuLeitor.exibirMenuCliente();
            }

        } else{
            System.out.println("Login ou senha INVÁLIDOS.");
        }
    }

}
