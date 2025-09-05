import java.util.Scanner;

public class at8 {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor da compra: R$ ");
        double valorCompra = scanner.nextDouble();

        System.out.print("Digite o valor pago: R$ ");
        double valorPago = scanner.nextDouble();

        if (valorPago < valorCompra) {
            System.out.println("Valor pago insuficiente.");
        } else {
            double troco = valorPago - valorCompra;
            System.out.printf("Troco total: R$ %.2f%n", troco);

            int trocoCentavos = (int) Math.round(troco * 100);

            int[] cedulas = {10000, 5000, 2000, 1000, 500, 200};
            String[] nomesCedulas = {"R$ 100", "R$ 50", "R$ 20", "R$ 10", "R$ 5", "R$ 2"};

            System.out.println("Troco em cédulas:");
            for (int i = 0; i < cedulas.length; i++) {
                int quantidade = trocoCentavos / cedulas[i];
                trocoCentavos %= cedulas[i];
                if (quantidade > 0) {
                    System.out.println(quantidade + " x " + nomesCedulas[i]);
                }
            }

            if (trocoCentavos > 0) {
                System.out.printf("Restante de R$ %.2f em moedas.%n", trocoCentavos / 100.0);
            }
        }

        scanner.close();
    }
}
