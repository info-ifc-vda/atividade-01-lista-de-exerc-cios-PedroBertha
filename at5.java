import java.util.Scanner;

public class at5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int TIMES = 5;
        final int JOGADORES_POR_TIME = 11;

        int menoresDe18 = 0;
        int jogadoresAcima80kg = 0;
        double somaAlturas = 0;
        int totalJogadores = TIMES * JOGADORES_POR_TIME;

        for (int time = 1; time <= TIMES; time++) {
            int somaIdadesTime = 0;

            System.out.println("\nTime " + time + ":");

            for (int jogador = 1; jogador <= JOGADORES_POR_TIME; jogador++) {
                System.out.println("Jogador " + jogador + ":");

                System.out.print("Idade: ");
                int idade = scanner.nextInt();

                System.out.print("Peso (kg): ");
                double peso = scanner.nextDouble();

                System.out.print("Altura (m): ");
                double altura = scanner.nextDouble();

                somaIdadesTime += idade;
                somaAlturas += altura;

                if (idade < 18) {
                    menoresDe18++;
                }

                if (peso > 80) {
                    jogadoresAcima80kg++;
                }
            }

            double mediaIdadeTime = (double) somaIdadesTime / JOGADORES_POR_TIME;
            System.out.printf("Média de idade do Time %d: %.2f anos%n", time, mediaIdadeTime);
        }

        double mediaAlturas = somaAlturas / totalJogadores;
        double porcentagemAcima80kg = (double) jogadoresAcima80kg / totalJogadores * 100;

        System.out.println("\n=== Estatísticas Gerais do Campeonato ===");
        System.out.println("Quantidade de jogadores com menos de 18 anos: " + menoresDe18);
        System.out.printf("Média das alturas dos jogadores: %.2f m%n", mediaAlturas);
        System.out.printf("Porcentagem de jogadores com mais de 80 kg: %.2f%%%n", porcentagemAcima80kg);

        scanner.close();
    }
}
