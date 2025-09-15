import java.util.Scanner;

public class Principal {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        double saldo = 10000.00;

        while (true) {
            System.out.println("\nOlá, bem-vindo(a) ao Banco Brasileiro!\n\nInsira (C) para consultar seu saldo.\nInsira (D) para depositar mais dinheiro.\nInsira (S) para sacar seu dinheiro.\nInsira (Q) para sair do sistema.\n");
            System.out.print("Insira: ");
            String escolha = scanner.nextLine();

            if (escolha.equalsIgnoreCase("C")) {
                System.out.printf("Seu Saldo: %.2f\n", saldo);
            }

            else if (escolha.equalsIgnoreCase("D")) {
                System.out.print("Quanto quero depositar: ");
                double deposito = scanner.nextInt();
                scanner.nextLine();
                saldo += deposito;
                System.out.printf("Novo Saldo: %.2f\n", saldo);
            }

            else if (escolha.equalsIgnoreCase("S")) {
                System.out.print("Quanto quero sacar: ");
                double saque = scanner.nextInt();
                scanner.nextLine();

                if (saque <= saldo) {
                    saldo -= saque;
                    System.out.printf("Sacado %.2f do seu saldo, retire seu dinheiro físico abaixo.\n", saque);
                } else {
                    System.out.println("Você não possui saldo suficiente!");
                }
            }

            else if (escolha.equalsIgnoreCase("Q")) {
                System.out.println("Agradecemos a preferência. Saindo do sistema...");
                break;
            }

            else {
                System.out.println("Erro, escolha uma das opções disponíveis!");
            }
        }

    }
}