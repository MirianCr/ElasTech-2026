package org.example.atividadeLambda;

public class ExercicioLambda {
    public static void main(String[] args) {

        Saudacao saudacao = () -> System.out.println("oi");

        saudacao.executar();
    }
}
