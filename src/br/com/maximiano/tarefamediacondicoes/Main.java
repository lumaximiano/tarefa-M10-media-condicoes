package br.com.maximiano.tarefamediacondicoes;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double nota1, nota2, nota3, nota4;
        double media;

        System.out.println("=== CÁLCULO DE MÉDIA ===\n");

        nota1 = lerNota(scanner, "1ª");
        nota2 = lerNota(scanner, "2ª");
        nota3 = lerNota(scanner, "3ª");
        nota4 = lerNota(scanner, "4ª");

        media = (nota1 + nota2 + nota3 + nota4) / 4;

        System.out.println("\nMédia: " + media);

        if (media >= 7) {
            System.out.println("Aprovado! Média de");
        } else if (media >= 5) {
            System.out.println("Recuperação! Média de");
        } else {
            System.out.println("Reprovado! Média de");
        }

        scanner.close();
    }

    public static double lerNota(Scanner scanner, String ordem) {
        double nota;
        while (true) {
            System.out.print("Digite a " + ordem + " nota (0 a 10): ");
            nota = scanner.nextDouble();

            if (nota >= 0 && nota <= 10) {
                break;
            } else {
                System.out.println("⚠️ Nota inválida! Digite um valor entre 0 e 10.");
            }
        }
        return nota;
    }
}