package org.example.atividadeStream;

import java.util.Arrays;
import java.util.List;

public class Exercicio2 {
    public static void main(String[] args) {

        List<String> frutas = Arrays.asList(
                "banana",
                "maçã",
                "uva",
                "laranja"
        );

        frutas.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }
}
