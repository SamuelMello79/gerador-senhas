import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite o nome de usuário: ");
        String nome = scan.nextLine();
        System.out.println("================");
        System.out.println("Senha: " + gerarSenha(nome));
    }

    private static String gerarSenha(String nome) {
        Random random = new Random();
        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < 4; i++) {
            int digito = random.nextInt(10);
            builder.append(digito);
        }

        return nome.toUpperCase() + builder;
    }
}