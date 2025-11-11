import view.Cadastro;
import view.Menu;
import view.Login;

public class Main {
    public static void main(String[] args) {
        Menu telaInicio = new Menu();
        boolean executando = true;

        while (executando) {
            int opcao = telaInicio.exibirMenu();
            switch (opcao){
                case 1:
                    Login abaLogin = new Login();
                    abaLogin.efetuandoLogin();
                    break;
                case 2:
                    Cadastro abaCadastro = new Cadastro();
                    abaCadastro.criarCadastro();
                    break;
                case 3:
                    executando = false;
                    break;
            }
        }
        System.out.println("App finalizado!");
    }
}