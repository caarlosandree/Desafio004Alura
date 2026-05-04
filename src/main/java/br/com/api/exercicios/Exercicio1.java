package br.com.api.exercicios;

import br.com.api.model.Pessoa;
import com.google.gson.Gson;

public class Exercicio1 {
    public static void main(String[] args) {
        executar();
    }

    public static void executar() {
        String jsonPessoa = """
            {
                "nome": "Carlos",
                "idade": 30,
                "cidade": "São Paulo"
            }
            """;

        Gson gson = new Gson();
        Pessoa pessoa = gson.fromJson(jsonPessoa, Pessoa.class);

        System.out.println("Nome: " + pessoa.nome());
        System.out.println("Idade: " + pessoa.idade());
        System.out.println("Cidade: " + pessoa.cidade());
    }
}
