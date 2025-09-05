import java.util.Scanner;
import java.text.DecimalFormat;

public class at1 {
      public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        DecimalFormat formatador = new DecimalFormat("#,##0.00");

        System.out.print("Digite o número de horas trabalhadas: ");
        double horasTrabalhadas = entrada.nextDouble();

        System.out.print("Digite o valor da hora trabalhada: R$ ");
        double valorHora = entrada.nextDouble();

        double salarioBruto = horasTrabalhadas * valorHora;

        double imposto = salarioBruto * 0.30;

        double salarioAReceber = salarioBruto - imposto;

        System.out.println("\n--- Resumo do Salário ---");
        System.out.println("Salário Bruto: R$ " + formatador.format(salarioBruto));
        System.out.println("Imposto (30%): R$ " + formatador.format(imposto));
        System.out.println("Salário a Receber: R$ " + formatador.format(salarioAReceber));

        entrada.close();
    }
}
