package br.com.api.exercicios;

import br.com.api.model.Editora;
import br.com.api.model.Livro;
import com.google.gson.Gson;

public class Exercicio3 {
    public static void main(String[] args) {
        executar();
    }

    public static void executar() {
        String jsonLivro = """
            {
                "titulo": "O Senhor dos Anéis",
                "autor": "J.R.R. Tolkien",
                "editora": {
                    "nome": "HarperCollins",
                    "cidade": "Londres"
                }
            }
            """;

        Gson gson = new Gson();
        Livro livro = gson.fromJson(jsonLivro, Livro.class);

        System.out.println("Título: " + livro.titulo());
        System.out.println("Autor: " + livro.autor());
        System.out.println("Editora: " + livro.editora().nome());
        System.out.println("Cidade da Editora: " + livro.editora().cidade());
    }
}
