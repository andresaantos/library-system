package controller;

import dao.BancoDeDados;
import model.Livro;
import java.util.Iterator;

public class LivroController {
    public void cadastroLivro(String titulo, String autor){
        int novoId = BancoDeDados.gerarNovoIdLivro();

        Livro novoLivro = new Livro(novoId, titulo, autor);

        BancoDeDados.adicionarLivro(novoLivro);

        System.out.println("Livro '" + titulo + "' cadastrado com sucesso!");
    }

    public void listarTodosLivros(){
        if(BancoDeDados.listaLivros.isEmpty()){
            System.out.println("Lista de Livros vazia!");
            return;
        }for(Livro l : BancoDeDados.listaLivros){
            System.out.println("ID: " + l.id + " | Título: " + l.titulo + " | Autor: " + l.autor + " | Disponível: " + (l.disponibilidade ? "Sim" : "Não"));
        }
    }

    public void editarLivro(int id, String novoTitulo, String novoAutor){
        for (Livro l : BancoDeDados.listaLivros){
            if (l.id==id){
                l.titulo = novoTitulo;
                l.autor = novoAutor;
                System.out.println("Livro atualizado com sucesso!");
                return;
            }
            System.out.println("Erro: Livro com ID " + id + " não encontrado.");
        }
    }

    public void excluirLivro(int id){
        Iterator<Livro> iterator = BancoDeDados.listaLivros.iterator();
        while (iterator.hasNext()){
            Livro l = iterator.next();
            if(l.id==id){
                iterator.remove();
                System.out.println("Livro removido com sucesso!");
                return;
            }
        }
        System.out.println("Livro foi encontrado!");
    }

    public Livro buscarLivro(int id){
        for (Livro l : BancoDeDados.listaLivros){
            if (l.id==id){
                return l;
            }
        }
        return null;
    }
}
