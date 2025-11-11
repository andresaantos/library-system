package view;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
    public int exibirMenu() {
        try {
            Scanner scan = new Scanner(System.in);
            System.out.println("(1) Fazer seu login");
            System.out.println("(2) Fazer seu cadastro");
            System.out.println("(3) Encerrar");
            int read = scan.nextInt();
            return read;
        } catch (InputMismatchException e){
            System.out.println("Erro ao tentar fazer um valor inteiro");
            return -1;
        }

    }
}
