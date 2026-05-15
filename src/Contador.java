
import java.util.Scanner;

public class Contador {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite as palavras separadas por espaço: ");
        String entrada = scanner.nextLine();

        // Separa a frase em palavras
        String[] palavras = entrada.split(" ");

        int quantidadeDePalavras = palavras.length;
        int impares = 0;
        int pares = 0;

        int qtdA = 0;
        int qtdE = 0;
        int qtdI = 0;
        int qtdO = 0;
        int qtdU = 0;

        for (String palavra : palavras) {

            // Verifica se a palavra tem número de letras par ou ímpar
            if (palavra.length() % 2 == 0) {
                pares++;
            } else {
                impares++;
            }

            // Conta as vogais
            for (char letra : palavra.toLowerCase().toCharArray()) {
                switch (letra) {
                    case 'a':
                        qtdA++;
                        break;
                    case 'e':
                        qtdE++;
                        break;
                    case 'i':
                        qtdI++;
                        break;
                    case 'o':
                        qtdO++;
                        break;
                    case 'u':
                        qtdU++;
                        break;
                }
            }
        }

        // relatório
        System.out.println("\nRelatório");
        System.out.println("Quantidade de palavras: " + quantidadeDePalavras);
        System.out.println("Quantidade de pares: " + pares);
        System.out.println("Quantidade de ímpares: " + impares);
        System.out.println("Quantidade de a: " + qtdA);
        System.out.println("Quantidade de e: " + qtdE);
        System.out.println("Quantidade de i: " + qtdI);
        System.out.println("Quantidade de o: " + qtdO);
        System.out.println("Quantidade de u: " + qtdU);

    }
}