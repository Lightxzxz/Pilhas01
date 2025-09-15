import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite uma palavra ou frase para verificar se é um palíndromo: ");
        String entrada = scanner.nextLine();

        String textoFormatado = entrada.replaceAll("[\\s\\p{Punct}]", "");

        if (Palindromo.ehPalindromo(textoFormatado)) {
            System.out.println("'" + entrada + "' é um palíndromo!");
        } else {
            System.out.println("'" + entrada + "' não é um palíndromo.");
        }

        scanner.close();

    }

    public static void testarPalavra(String palavra) {
        String formatada = palavra.replaceAll("[\\s\\p{Punct}]", "");
        String resultado = Palindromo.ehPalindromo(formatada) ? "É palíndromo" : "Não é palíndromo";
        System.out.println(palavra + ": " + resultado);
    }
}