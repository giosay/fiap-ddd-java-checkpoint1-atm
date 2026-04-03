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
