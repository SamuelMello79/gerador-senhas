import java.util.Random;

public class Util {

    private final static String ALFANUMERICOS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private final static String NUMEROS = "0123456789";
    private final static String CARACTERES = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz" ;

    public static String gerarSenhaComNomeEQuatroDigitos(String nome) {
        Random random = new Random();
        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < 4; i++) {
            int digito = random.nextInt(10);
            builder.append(digito);
        }

        return nome.toUpperCase() + builder;
    }

    public static String gerarSenhaComNNumerosAleatorios(int n) {
        Random random = new Random();
        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int digito = random.nextInt(10);
            builder.append(digito);
        }

        return builder.toString();
    }

    public static String gerarSenhaComNDigitosAleatorios(int n) {
        Random random = new Random();
        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int indice = random.nextInt(ALFANUMERICOS.length());
            builder.append(ALFANUMERICOS.charAt(indice));
        }
        return builder.toString();
    }

    public static String gerarSenhaComNCaracteresENNumeros(int c, int n) {
        Random random = new Random();
        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < c; i++) {
            int indice = random.nextInt(CARACTERES.length());
            builder.append(CARACTERES.charAt(indice));
        }

        for (int i = 0; i < n; i++) {
            int indice = random.nextInt(NUMEROS.length());
            builder.append(NUMEROS.charAt(indice));
        }

        return builder.toString();
    }
}
