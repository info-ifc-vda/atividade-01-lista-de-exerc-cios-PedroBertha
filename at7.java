import java.util.Scanner;

public class at7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro o numero: ");
        int num1 = scanner.nextInt();

        System.out.print("Digite o primeiro o numero: ");
        int num2 = scanner.nextInt();
    
        int inicio = Math.min(num1, num2) + 1;
        int fim = Math.max(num1, num2) - 1;

        System.out.println(
            (inicio > fim)
                ? "Não há numeros no intervalo entre" + num1 + "e" + num2
                : "Fatorial dos numeros no intervalo entre " + num1 + "e" + num2
        );

         if (inicio <= fim) {
            for (int i = inicio; i <= fim; i++) {
                long fatorial = 1;
                for (int j = 1; j <= i; j++) {
                    fatorial *= j;
                }
                System.out.printf("%d! = %d%n", i, fatorial);
            }
            scanner.close();
        }
    }       
}
