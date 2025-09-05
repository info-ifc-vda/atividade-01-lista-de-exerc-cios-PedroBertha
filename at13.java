import java.util.ArrayList;
import java.util.Scanner;

public class at13 {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] vetorA = new int[10];
        int[] vetorB = new int[5];

        ArrayList<Integer> resultado1 = new ArrayList<>();
        ArrayList<Integer> resultado2 = new ArrayList<>();

        System.out.println("Digite 10 números inteiros para o Vetor A:");
        for (int i = 0; i < vetorA.length; i++) {
            System.out.print("A[" + i + "]: ");
            vetorA[i] = scanner.nextInt();
        }

        System.out.println("\nDigite 5 números inteiros para o Vetor B:");
        for (int i = 0; i < vetorB.length; i++) {
            System.out.print("B[" + i + "]: ");
            vetorB[i] = scanner.nextInt();

            for (int valor : vetorA) {
            boolean ehPar = valor % 2 == 0;

            if (ehPar) {
                for (int b : vetorB) {
                    resultado1.add(valor + b);
                }
            } else {
                int qtdDivisores = 0;
                for (int b : vetorB) {
                    qtdDivisores += (b != 0 && valor % b == 0) ? 1 : 0;
                }
                resultado2.add(qtdDivisores);
            }
        }

        System.out.println("\n Vetor Resultante 1 (somas dos pares de A com B):");
        System.out.println(resultado1);

        System.out.println("\n Vetor Resultante 2 (quantidade de divisores dos ímpares de A no vetor B):");
        System.out.println(resultado2);

        scanner.close();
    }
}
}
