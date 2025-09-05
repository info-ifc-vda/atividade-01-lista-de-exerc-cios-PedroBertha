import java.util.Scanner;

public class at10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int contadorPrimos = 0;

        System.out.println("Digite 10 números inteiros:");

        for (int i = 1; i <= 10; i++) {
            System.out.print("Número " + i + ": ");
            int numero = scanner.nextInt();

            if (ehPrimo(numero)) {
                contadorPrimos++;
            }
        }

        System.out.println("Quantidade de números primos digitados: " + contadorPrimos);
        scanner.close();
    }

    public static boolean ehPrimo(int num) {
        if (num <= 1) return false;

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }

        return true;
    }
}
