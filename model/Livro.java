package model;

public class Livro {
    public int id;
    public String titulo;
    public String autor;
    public boolean disponibilidade;

    public Livro(int id, String titulo, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.disponibilidade = true;
    }

    public void emprestar() throws Exception{
            if(this.disponibilidade){
                disponibilidade = false;
                System.out.println("Emprestado com sucesso");
            } else {
                throw new Exception("O livro já está emprestado.");
            }
    }

    public void devolver() throws Exception{
            if(!this.disponibilidade){
                disponibilidade = true;
                System.out.println("Devolvido com sucesso");
            } else {
                throw new Exception("Este livro já disponivel!");
            }
    }
}
