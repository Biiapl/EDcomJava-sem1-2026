import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vetorA = new int[25];
        int[] vetorB = new int[25];
        int[] vetorC = new int[50]; // vai intercalar A e B

        // Leitura do vetor A
        System.out.println("Digite 5 números para o vetor A:");
        for (int i = 0; i < 5; i++) {
            vetorA[i] = sc.nextInt();
        }

        // Leitura do vetor B
        System.out.println("Digite 5 números para o vetor B:");
        for (int i = 0; i < 5; i++) {
            vetorB[i] = sc.nextInt();
        }

        // Intercalação dos vetores
        for (int i = 0; i < 5; i++) {
            vetorC[2 * i] = vetorA[i];
            vetorC[2 * i + 1] = vetorB[i];
        }

        // Exibição do vetor resultante
        System.out.println("Vetor intercalado C:");
        for (int i = 0; i < vetorC.length; i++) {
            System.out.print(vetorC[i] + " ");
        }
    }
}

