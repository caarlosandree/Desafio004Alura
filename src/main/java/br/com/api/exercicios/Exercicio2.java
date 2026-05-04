package br.com.api.exercicios;

import br.com.api.model.Pessoa;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class Exercicio2 {
    public static void main(String[] args) {
        executar();
    }

    public static void executar() {
        // Gson com configuração flexível - ignora campos desconhecidos e permite campos ausentes
        Gson gson = new GsonBuilder()
                .setLenient()
                .create();

        // JSON com campo adicional (profissao) e campo ausente (cidade)
        String jsonPessoa = """
            {
                "nome": "Ana",
                "idade": 25,
                "profissao": "Desenvolvedora"
            }
            """;

        Pessoa pessoa = gson.fromJson(jsonPessoa, Pessoa.class);

        System.out.println("Nome: " + pessoa.nome());
        System.out.println("Idade: " + pessoa.idade());
        System.out.println("Cidade: " + (pessoa.cidade() != null ? pessoa.cidade() : "N/A"));

        // JSON com todos os campos
        String jsonPessoaCompleto = """
            {
                "nome": "Pedro",
                "idade": 35,
                "cidade": "Rio de Janeiro"
            }
            """;

        Pessoa pessoaCompleta = gson.fromJson(jsonPessoaCompleto, Pessoa.class);

        System.out.println("\n--- Pessoa Completa ---");
        System.out.println("Nome: " + pessoaCompleta.nome());
        System.out.println("Idade: " + pessoaCompleta.idade());
        System.out.println("Cidade: " + pessoaCompleta.cidade());
    }
}
