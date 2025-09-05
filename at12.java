import java.util.Scanner;
import java.util.ArrayList;

public class at12 {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] vetorA = new int[10];
        int[] vetorB = new int[10];
        ArrayList<Integer> vetorNaoComuns = new ArrayList<>();

        System.out.println("Digite 10 números para o Vetor A:");
        for (int i = 0; i < 10; i++) {
            System.out.print("A[" + i + "]: ");
            vetorA[i] = scanner.nextInt();
        }

        System.out.println("\nDigite 10 números para o Vetor B:");
        for (int i = 0; i < 10; i++) {
            System.out.print("B[" + i + "]: ");
            vetorB[i] = scanner.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            boolean existeEmB = contem(vetorB, vetorA[i]);
            vetorNaoComuns.add(!existeEmB ? vetorA[i] : -1);  
        }

        for (int i = 0; i < 10; i++) {
            boolean existeEmA = contem(vetorA, vetorB[i]);
            vetorNaoComuns.add(!existeEmA ? vetorB[i] : -1); 
        }

        vetorNaoComuns.removeIf(n -> n == -1);

        System.out.println("\nNúmeros não comuns entre os vetores:");
        System.out.println(vetorNaoComuns);
        
        scanner.close();
    }

    public static boolean contem(int[] vetor, int valor) {
        for (int v : vetor) {
            if (v == valor) return true;
        }
        return false;
    }
}
