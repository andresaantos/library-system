package dao;
import java.util.ArrayList;
import java.util.List;
import model.Emprestimo;
import model.Livro;
import model.Usuario;


public class BancoDeDados {
    public static List<Livro> listaLivros = new ArrayList<>();

    public static List<Emprestimo> listaEmprestimos = new ArrayList<>();

    private static int contadorLivros = 1;

    public static void adicionarEmprestimo(Emprestimo emprestimo) {
        listaEmprestimos.add(emprestimo);
        System.out.println("Empréstimo registrado no histórico do banco!");
    }


    public static int gerarNovoIdLivro(){
        return contadorLivros++;
    }

    public static void adicionarLivro(Livro novoLivro){
        listaLivros.add(novoLivro);
        System.out.println("Livro salvo no banco de dados!");
    }

    private static List<Usuario> listaUsuarios = new ArrayList<>();

    public static void salvar(Usuario u) {
        listaUsuarios.add(u);
        System.out.println("Usuário " + u.getLogin() + " salvo no banco!");
    }
    public static Usuario buscarPorLogin(String login) {
        for (Usuario u : listaUsuarios) {
            if (u.getLogin().equals(login)) {
                return u;
            }
        }
        return null;
    }

    public static model.Emprestimo buscarEmprestimoAtivo(model.Leitor leitor, model.Livro livro) {
        for (model.Emprestimo e : listaEmprestimos) {
            if (e.isAtivo() && e.getLivro().id == livro.id && e.getLeitor().getId() == leitor.getId()) {
                return e;
            }
        }
        return null;
    }
}
