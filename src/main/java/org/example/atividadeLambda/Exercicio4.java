package org.example.atividadeLambda;

public class Exercicio4 {

    public static void repetir(Acao acao) {
        acao.executar();
        acao.executar();
    }

    public static void main(String[] args) {

        repetir(() -> System.out.println("oi"));

    }
}
