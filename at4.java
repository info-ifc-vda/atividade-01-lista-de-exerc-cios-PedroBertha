import java.util.Scanner;

public class at4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada
        System.out.print("Digite o código do produto (1 a 40): ");
        int codigo = scanner.nextInt();

        System.out.print("Digite a quantidade comprada: ");
        int quantidade = scanner.nextInt();

        double precoUnitario = 0;

        // Tabela I
        if (codigo >= 1 && codigo <= 10) {
            precoUnitario = 10.0;
        } else if (codigo >= 11 && codigo <= 20) {
            precoUnitario = 15.0;
        } else if (codigo >= 21 && codigo <= 30) {
            precoUnitario = 20.0;
        } else if (codigo >= 31 && codigo <= 40) {
            precoUnitario = 40.0;
        } else {
            System.out.println("Código inválido!");
            scanner.close();
            return;
        }

        // Cálculos
        double total = precoUnitario * quantidade;
        double desconto = 0;

        // Tabela II
        if (total <= 250) {
            desconto = total * 0.05;
        } else if (total <= 500) {
            desconto = total * 0.10;
        } else {
            desconto = total * 0.15;
        }

        double totalFinal = total - desconto;

        // Saída
        System.out.printf("Preço unitário: R$ %.2f%n", precoUnitario);
        System.out.printf("Preço total da nota: R$ %.2f%n", total);
        System.out.printf("Desconto: R$ %.2f%n", desconto);
        System.out.printf("Preço final após desconto: R$ %.2f%n", totalFinal);

        scanner.close();
    }
}
