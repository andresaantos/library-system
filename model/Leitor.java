package model;
import java.util.ArrayList;
import java.util.List;

public class Leitor extends Usuario{
    private List<Livro> livrosComigo = new ArrayList<>();

    public Leitor(String login, String senha) {
        super(login, senha, "LEITOR");
    }

    public List<Livro> getLivrosComigo() {
        return this.livrosComigo;
    }

    public void adicionarLivro(Livro livro) {
        this.livrosComigo.add(livro);
    }

    public void removerLivro(Livro livro) {
        this.livrosComigo.remove(livro);
    }
}
