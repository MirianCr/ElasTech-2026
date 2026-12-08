package org.example.atividadeLambda;

public class Exercicio3 {
    public static void main(String[] args) {

        Calculo soma = (a, b) -> a + b;

        Calculo multiplicacao = (a, b) -> a * b;

        Calculo maior = (a, b) -> Math.max(a, b);

        System.out.println("Soma: " + soma.calcular(5, 3));
        System.out.println("Multiplicação: " + multiplicacao.calcular(5, 3));
        System.out.println("Maior: " + maior.calcular(5, 3));
    }
}
