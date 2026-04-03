import java.util.Scanner;

public class FiapBankAtm {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Cadastro do nome
        System.out.print("Digite seu nome completo: ");
        String nomeCompleto = scanner.nextLine().trim();
        String primeiroNome = nomeCompleto.split(" ")[0];

        System.out.println("Bem-vindo(a), " + primeiroNome + "!");

        // Senha forte
        String senha;
        String regex = "^(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*()\\-_+=?><]).{8,}$";

        do {
            System.out.print("Crie uma senha forte: ");
            senha = scanner.nextLine();

            if (!senha.matches(regex)) {
                System.out.println("Senha fraca! Tente novamente.");
            }

        } while (!senha.matches(regex));

        // Login
        int tentativas = 0;
        boolean acessoLiberado = false;

        while (tentativas < 3) {
            System.out.print("Digite sua senha: ");
            String tentativa = scanner.nextLine();

            if (tentativa.equals(senha)) {
                acessoLiberado = true;
                break;
            } else {
                tentativas++;
                System.out.println("Senha incorreta!");
            }
        }

        if (!acessoLiberado) {
            System.out.println("ACESSO BLOQUEADO");
            scanner.close();
            return;
        }

        // Menu
        double saldo = 0.0;
        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("[1] Consultar Saldo");
            System.out.println("[2] Fazer Depósito");
            System.out.println("[3] Fazer Saque");
            System.out.println("[4] Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Entrada inválida!");
                opcao = 0;
                continue;
            }

            switch (opcao) {

                case 1:
                    System.out.printf("Saldo atual: R$ %.2f\n", saldo);
                    break;

                case 2:
                    System.out.print("Digite o valor do depósito: ");
                    try {
                        double deposito = Double.parseDouble(scanner.nextLine());

                        if (deposito > 0) {
                            saldo += deposito;
                            System.out.println("Depósito realizado!");
                        } else {
                            System.out.println("Valor inválido!");
                        }

                    } catch (Exception e) {
                        System.out.println("Entrada inválida!");
                    }
                    break;

                case 3:
                    System.out.print("Digite o valor do saque: ");
                    try {
                        double saque = Double.parseDouble(scanner.nextLine());

                        if (saque <= 0) {
                            System.out.println("Valor inválido!");
                        } else if (saque > saldo) {
                            System.out.println("Saldo insuficiente!");
                        } else {
                            saldo -= saque;
                            System.out.println("Saque realizado!");
                        }

                    } catch (Exception e) {
                        System.out.println("Entrada inválida!");
                    }
                    break;

                case 4:
                    System.out.println("O FIAP Bank agradece sua preferência!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 4);

        scanner.close();
    }
}