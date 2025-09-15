import java.util.Stack;

public class Palindromo {

    public static boolean ehPalindromo(String palavra) {
        Stack<Character> pilha = new Stack<>();

        for (char c : palavra.toCharArray()) {
            pilha.push(c);
        }

        StringBuilder palavraInvertida = new StringBuilder();
        while (!pilha.isEmpty()) {
            palavraInvertida.append(pilha.pop());
        }

        return palavra.equalsIgnoreCase(palavraInvertida.toString());
    }
}