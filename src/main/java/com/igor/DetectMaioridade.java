package com.igor;

public class DetectMaioridade {
    public static void main(String[] args){
        int idade = 17;

        if(idade >= 18){
            System.out.println("Maior de idade, aprovado");
        } else{
            System.out.println("Menor de idade, reprovado");
        }
    }
}