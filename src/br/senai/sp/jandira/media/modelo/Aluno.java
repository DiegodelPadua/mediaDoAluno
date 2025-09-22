package br.senai.sp.jandira.media.modelo;

import java.util.Scanner;

public class Aluno {
    String nomeDoAluno;
    double nota1;
    double nota2;
    double nota3;
    double nota4;
    double media;



    public void obterDados() {
        Scanner leitor =new Scanner(System.in);
        System.out.println("***CÁLCULO DE MÉDIA ESCOLAR***");
        System.out.println("-------------------------------------------------");

        //Obtendo o nome do aluno
        System.out.println("Digite o nome do Aluno(a):");
        nomeDoAluno = leitor.nextLine();

        //Obtendo os valores das notas
        System.out.println("Digite o valor da primeira nota:");
        nota1 = leitor.nextDouble();
        System.out.println("Digite o valor da segunda nota:");
        nota2 = leitor.nextDouble();
        System.out.println("Digite o valor da terceira nota:");
        nota3 = leitor.nextDouble();
        System.out.println("Digite o valor da quarta nota:");
        nota4 = leitor.nextDouble();
        System.out.println("-------------------------------------------------");

        calcularMedia();




    }
    public void calcularMedia(){
        media = (nota1 + nota2 + nota3 + nota4)/4;

        definirSituacaoDoAluno();

    }
    public void definirSituacaoDoAluno(){
        if(media >= 5){
            System.out.println("Média do Aluno " + media);
            System.out.println("O(a) aluno(a): " + nomeDoAluno + " está Aprovado!");
            System.out.println("-------------------------------------------------");




        }else{
            System.out.println("Média do Aluno " + media);
            System.out.println("O(a) aluno(a): " + nomeDoAluno + " está REPROVADO!");
            System.out.println("--------------------------------------------------");



        }


    }

}

