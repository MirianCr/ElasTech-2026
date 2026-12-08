package org.example.lambda2;

import java.util.function.Consumer;

public class Exercicio2Consumer {
    public static void main(String[] args) {

        Consumer<String> saudacao =
                nome -> System.out.println("Olá, " + nome);

        saudacao.accept("Flora");

        Consumer<String> maiusculo =
                nome -> System.out.println(nome.toUpperCase());

        maiusculo.accept("Flora");
    }
}
