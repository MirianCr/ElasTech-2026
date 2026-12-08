package org.example.atividadeLambda;

public class Exercicio2 {
    public static void main(String[] args) {

        Impressora maiuscula = texto ->
                System.out.println(texto.toUpperCase());

        Impressora minuscula = texto ->
                System.out.println(texto.toLowerCase());

        maiuscula.imprimir("Java Lambda");
        minuscula.imprimir("Java Lambda");
    }
}
