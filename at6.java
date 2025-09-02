import java.util.Scanner;

public class at6 {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);

        System.out.print("Digite um número inteiro não negativo: ");
        int numero = scanner.nextInt();

        long fatariol = 1;

        if (numero >= 0) {
            for (int i = 1; i <= numero; i++) {
                fatariol *= i;
            }
        }

        String mensagen = (numero < 0)
            ? "Fatorial não existe para numeros negativos"
            : String.format("O fatorial de %d é: %d", numero, fatariol);

        System.out.println(mensagen);

        scanner.close();
    }
}
