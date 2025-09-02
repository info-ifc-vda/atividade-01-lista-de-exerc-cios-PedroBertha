import java.util.Scanner;
import java.text.DecimalFormat;

public class at1 {
      public static void main(String[] args) {
        // Cria um objeto Scanner para ler a entrada do usuário
        Scanner entrada = new Scanner(System.in);
        
        // Formata os números para exibir duas casas decimais
        DecimalFormat formatador = new DecimalFormat("#,##0.00");

        // Solicita e lê o número de horas trabalhadas
        System.out.print("Digite o número de horas trabalhadas: ");
        double horasTrabalhadas = entrada.nextDouble();

        // Solicita e lê o valor da hora trabalhada
        System.out.print("Digite o valor da hora trabalhada: R$ ");
        double valorHora = entrada.nextDouble();

        // 1. Calcula o salário bruto
        double salarioBruto = horasTrabalhadas * valorHora;

        // 2. Calcula o valor do imposto (30% do salário bruto)
        double imposto = salarioBruto * 0.30;

        // 3. Calcula o salário a receber (salário bruto - imposto)
        double salarioAReceber = salarioBruto - imposto;

        // Exibe os resultados formatados
        System.out.println("\n--- Resumo do Salário ---");
        System.out.println("Salário Bruto: R$ " + formatador.format(salarioBruto));
        System.out.println("Imposto (30%): R$ " + formatador.format(imposto));
        System.out.println("Salário a Receber: R$ " + formatador.format(salarioAReceber));

        // Fecha o objeto Scanner para liberar recursos
        entrada.close();
    }
}
