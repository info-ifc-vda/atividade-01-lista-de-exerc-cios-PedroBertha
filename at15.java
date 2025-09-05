import java.util.Scanner;

public class at15 {
        public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] matriz = new int[7][7];
        int[] maioresLinhas = new int[7];
        int[] menoresColunas = new int[7];

        // Leitura da matriz
        System.out.println("Digite os elementos da matriz 7x7:");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                System.out.printf("Elemento [%d][%d]: ", i, j);
                matriz[i][j] = scanner.nextInt();
            }
        }

        // Inicializa maioresLinhas com o primeiro elemento de cada linha
        for (int i = 0; i < 7; i++) {
            maioresLinhas[i] = matriz[i][0];
        }

        // Inicializa menoresColunas com o primeiro elemento de cada coluna
        for (int j = 0; j < 7; j++) {
            menoresColunas[j] = matriz[0][j];
        }

        // Calcula o maior de cada linha
        for (int i = 0; i < 7; i++) {
            for (int j = 1; j < 7; j++) {
                maioresLinhas[i] = (matriz[i][j] > maioresLinhas[i]) ? matriz[i][j] : maioresLinhas[i];
            }
        }

        // Calcula o menor de cada coluna
        for (int j = 0; j < 7; j++) {
            for (int i = 1; i < 7; i++) {
                menoresColunas[j] = (matriz[i][j] < menoresColunas[j]) ? matriz[i][j] : menoresColunas[j];
            }
        }

        // Exibe a matriz
        System.out.println("\nMatriz 7x7:");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        // Exibe o vetor dos maiores elementos das linhas
        System.out.println("\nMaior elemento de cada linha:");
        for (int i = 0; i < 7; i++) {
            System.out.print(maioresLinhas[i] + " ");
        }
        System.out.println();

        // Exibe o vetor dos menores elementos das colunas
        System.out.println("\nMenor elemento de cada coluna:");
        for (int j = 0; j < 7; j++) {
            System.out.print(menoresColunas[j] + " ");
        }
        System.out.println();

        scanner.close();
    }
}
