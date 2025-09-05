import java.util.Scanner;

public class at14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] codigos = new int[10];
        double[] saldos = new double[10];

        System.out.println("=== Cadastro das Contas ===");
        for (int i = 0; i < 10; i++) {
            int codigo;
            boolean codigoValido;

            do {
                System.out.print("Digite o código da conta " + (i + 1) + ": ");
                codigo = scanner.nextInt();

                codigoValido = true;

                for (int j = 0; j < i; j++) {
                    if (codigos[j] == codigo) {
                        System.out.println("Código já cadastrado, informe outro.");
                        codigoValido = false;
                        break;
                    }
                }
            } while (!codigoValido);

            codigos[i] = codigo;

            System.out.print("Digite o saldo inicial da conta " + codigo + ": ");
            saldos[i] = scanner.nextDouble();
        }

        int opcao;

        do {
            System.out.println("\n=== Menu ===");
            System.out.println("1 - Efetuar depósito");
            System.out.println("2 - Efetuar saque");
            System.out.println("3 - Consultar ativo bancário");
            System.out.println("4 - Finalizar programa");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Informe o código da conta para depósito: ");
                    int codigoDep = scanner.nextInt();
                    int idxDep = buscarConta(codigos, codigoDep);

                    if (idxDep == -1) {
                        System.out.println("Conta não encontrada.");
                    } else {
                        System.out.print("Informe o valor do depósito: ");
                        double valorDep = scanner.nextDouble();
                        if (valorDep > 0) {
                            saldos[idxDep] += valorDep;
                            System.out.println("Depósito realizado com sucesso.");
                        } else {
                            System.out.println("Valor inválido para depósito.");
                        }
                    }
                    break;

                case 2: 
                    System.out.print("Informe o código da conta para saque: ");
                    int codigoSaq = scanner.nextInt();
                    int idxSaq = buscarConta(codigos, codigoSaq);

                    if (idxSaq == -1) {
                        System.out.println("Conta não encontrada.");
                    } else {
                        System.out.print("Informe o valor do saque: ");
                        double valorSaq = scanner.nextDouble();
                        if (valorSaq > 0 && valorSaq <= saldos[idxSaq]) {
                            saldos[idxSaq] -= valorSaq;
                            System.out.println("Saque realizado com sucesso.");
                        } else {
                            System.out.println("Saldo insuficiente ou valor inválido.");
                        }
                    }
                    break;

                case 3:
                    double soma = 0;
                    for (double saldo : saldos) {
                        soma += saldo;
                    }
                    System.out.printf("Ativo bancário total: R$ %.2f\n", soma);
                    break;

                case 4: 
                    System.out.println("Encerrando programa...");
                    break;

                default:
                    System.out.println("Opção inválida, tente novamente.");
            }

        } while (opcao != 4);

        scanner.close();
    }

    private static int buscarConta(int[] codigos, int codigo) {
        for (int i = 0; i < codigos.length; i++) {
            if (codigos[i] == codigo) {
                return i;
            }
        }
        return -1;
    }
}
