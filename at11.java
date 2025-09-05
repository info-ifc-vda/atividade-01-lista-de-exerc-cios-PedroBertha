import java.util.Scanner;

public class at11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int contadorLinhas = 0;
        boolean continuar = true;

        System.out.println("Digite números positivos. Digite 0 ou negativo para sair.");

        while (continuar) {
            System.out.print("Digite um número: ");
            double numero = scanner.nextDouble();

            continuar = (numero > 0) ? true : false;

            System.out.println((continuar) ? "" : "Encerrando o programa.");

            if (continuar) {
                System.out.println((contadorLinhas % 20 == 0)
                    ? String.format("%-10s%-15s%-15s%n---------------------------------------------",
                        "Valor", "Cubo", "Raiz Quadrada")
                    : "");

                // Cálculos e impressão
                double cubo = Math.pow(numero, 3);
                double raiz = Math.sqrt(numero);

                System.out.printf("%-10.2f%-15.2f%-15.2f%n", numero, cubo, raiz);
                contadorLinhas++;
            }
        }

        scanner.close();
    }
}
