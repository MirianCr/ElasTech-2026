package org.example.lambda2;

import java.util.function.Function;

public class Exercicio5Function {
    public static void main(String[] args) {

        Function<Integer, String> formatarNota =
                numero -> "Nota fiscal nº: " + numero;

        String notaFormatada =
                formatarNota.apply(1542);

        System.out.println(notaFormatada);

        Function<String, Integer> contarLetras =
                palavra -> palavra.length();

        Integer totalLetras =
                contarLetras.apply("Professor");

        System.out.println(
                "A palavra 'Professor' tem "
                        + totalLetras
                        + " letras."
        );
    }
}
