package arrays;

import java.util.Scanner;

public class Array02 {
    public static void main(String[] args) {
        double[] nota = new double[4];
        Scanner input = new Scanner(System.in);
        double somatoria = 0;
        double media;

        for (int i = 0; i < nota.length; i++) {
            System.out.print("Digite a " + (i + 1) + "° nota: ");
            nota[i] = input.nextDouble();
            somatoria = somatoria + nota[i];
        }

        media = somatoria / nota.length;
        System.out.printf("\nNota final: %.1f%n", media);

        input.close();

        if (media >= 7) {
            System.out.println("\nAluno Aprovado!!");
        } else {
            System.out.println("\nAluno Reprovado!!");
        }
    }
}