import java.util.Scanner;

public class at3 {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Leitura dos lados
        System.out.print("Digite o lado A: ");
        double ladoA = scanner.nextDouble();

        System.out.print("Digite o lado B: ");
        double ladoB = scanner.nextDouble();

        System.out.print("Digite o lado C: ");
        double ladoC = scanner.nextDouble();

        // Leitura dos ângulos
        System.out.print("Digite o ângulo 1 (em graus): ");
        double ang1 = scanner.nextDouble();

        System.out.print("Digite o ângulo 2 (em graus): ");
        double ang2 = scanner.nextDouble();

        System.out.print("Digite o ângulo 3 (em graus): ");
        double ang3 = scanner.nextDouble();

        System.out.println();

        // Verificação da validade do triângulo
        if (ang1 + ang2 + ang3 != 180) {
            System.out.println("Os ângulos não formam um triângulo válido.");
        } else {

            // Classificação pelo ângulo
            if (ang1 == 90 || ang2 == 90 || ang3 == 90) {
                System.out.println("Triângulo Retângulo.");
            } else if (ang1 > 90 || ang2 > 90 || ang3 > 90) {
                System.out.println("Triângulo Obtusângulo.");
            } else {
                System.out.println("Triângulo Acutângulo.");
            }

            // Classificação pelos lados
            if (ladoA == ladoB && ladoB == ladoC) {
                System.out.println("Triângulo Equilátero.");
            } else if (ladoA == ladoB || ladoA == ladoC || ladoB == ladoC) {
                System.out.println("Triângulo Isósceles.");
            } else {
                System.out.println("Triângulo Escaleno.");
            }
        }

        scanner.close();
    }
}
