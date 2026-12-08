package org.example.atividadeStream;

import java.util.Arrays;
import java.util.List;

public class Exercicio3 {
    public static void main(String[] args) {

        List<String> cidades = Arrays.asList(
                "São Paulo",
                "Belo Horizonte",
                "Salvador",
                "Rio de Janeiro",
                "Santos",
                "Curitiba"
        );

        long quantidade = cidades.stream()
                .filter(cidade -> cidade.startsWith("S"))
                .count();

        System.out.println("Quantidade: " + quantidade);
    }
}
