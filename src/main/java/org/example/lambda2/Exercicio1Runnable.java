package org.example.lambda2;

public class Exercicio1Runnable{
    public static void main(String[] args) {

        Runnable acao1 = () -> System.out.println("Executando tarefa");

        Runnable acao2 = () -> System.out.println("Segunda tarefa executada");

        acao1.run();
        acao2.run();
    }
}
