import java.util.Scanner;

public class Menu {
    static void init() {
        exibirMensagem();
        selecionarOpcao();
    }

    private static void selecionarOpcao() {
        Scanner scanner = new Scanner(System.in);
        int opcao;
        do {
            exibirOpcoes();
            System.out.print("\nDigite uma opção: ");
            opcao = Integer.parseInt(scanner.nextLine());
            switch (opcao) {
                case 1:
                    gerarSenhaComNomeE4Digitos(scanner);
                    break;
                case 2:
                    gerarSenhaComNDigitosAleatorios(scanner);
                    break;
                case 3:
                    gerarSenhaComNNumerosAleatorios(scanner);
                    break;
                case 4:
                    gerarSenhaComNCaracteresENNumeros(scanner);
                    break;
                case 0:
                    exibirMensagemFinal();
                    break;
                default:
                    System.out.println("Opção inválida! Por favor, tente novamente.");
            }
        } while (opcao != 0);
    }

    private static void gerarSenhaComNomeE4Digitos(Scanner scanner) {
        System.out.print("Digite o primeiro nome: ");
        String nome = scanner.nextLine();
        String senha = Util.gerarSenhaComNomeEQuatroDigitos(nome);
        exibirNovaSenha(senha);
    }

    private static void gerarSenhaComNNumerosAleatorios(Scanner scanner) {
        System.out.print("Digite a quantidade de numeros esperados: ");
        int n = Integer.parseInt(scanner.nextLine());
        String senha = Util.gerarSenhaComNNumerosAleatorios(n);
        exibirNovaSenha(senha);
    }

    private static void gerarSenhaComNDigitosAleatorios(Scanner scanner) {
        System.out.print("Digite a quantidade de digitos esperados: ");
        int n = Integer.parseInt(scanner.nextLine());
        String senha = Util.gerarSenhaComNDigitosAleatorios(n);
        exibirNovaSenha(senha);
    }

    private static void gerarSenhaComNCaracteresENNumeros(Scanner scanner) {
        System.out.print("Digite a quantidade de caracteres esperados: ");
        int n = Integer.parseInt(scanner.nextLine());

        System.out.print("Digite a quantidade de numeros esperados: ");
        int c = Integer.parseInt(scanner.nextLine());

        String senha = Util.gerarSenhaComNCaracteresENNumeros(c, n);
        exibirNovaSenha(senha);
    }

    private static void exibirOpcoes() {
        System.out.println("\n======= OPÇÕES =======\n");
        System.out.println("0. Finalizar operações");
        System.out.println("1. Gerar senha no padrão 'NOME4312'");
        System.out.println("2. Gerar senha com n digitos alfanumericos (n = 6, senha = 'Ac12Ed')");
        System.out.println("3. Gerar senha com n digitos numericos (n = 4, senha = '1375')");
        System.out.println("4. Gerar senha com n digitos alfanumericos e n digitos numericos (c = 4, c = 4, senha = 'AFeD3478') ");
    }

    private static void exibirMensagem() {
        System.out.print("\n===================================\n");
        System.out.print("\nBem-vindo ao sistema para geração de senha!\n");
        System.out.print("\n===================================\n");
    }

    private static void exibirMensagemFinal() {
        System.out.print("\n===================================\n");
        System.out.print("\nEncerrando sistema..\nAté a próxima!\n");
        System.out.print("\n===================================\n");
    }

    private static void exibirNovaSenha(String senha) {
        System.out.print("\n===================================\n");
        System.out.print("\nNova senha= " + senha + "\n");
        System.out.print("\n===================================\n");
    }

}
