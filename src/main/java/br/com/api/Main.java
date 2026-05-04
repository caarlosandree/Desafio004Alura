package br.com.api;

import br.com.api.exercicios.Exercicio1;
import br.com.api.exercicios.Exercicio2;
import br.com.api.exercicios.Exercicio3;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n=== Menu de Exercícios ===");
            System.out.println("1 - Exercício 1: Desserialização básica de JSON");
            System.out.println("2 - Exercício 2: Gson com configuração flexível");
            System.out.println("3 - Exercício 3: Desserialização de objeto aninhado");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir newline
            
            switch (opcao) {
                case 1:
                    Exercicio1.executar();
                    break;
                case 2:
                    Exercicio2.executar();
                    break;
                case 3:
                    Exercicio3.executar();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}
