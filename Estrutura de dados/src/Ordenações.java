import java.util.Arrays;

public class Ordenações {

    public static void main(String[] args) {

        int[] vetor1 = {25, 57, 48, 37, 12, 92, 86, 33};
        int[] vetor2 = {25, 57, 48, 37, 12, 92, 86, 33};
        int[] vetor3 = {25, 57, 48, 37, 12, 92, 86, 33};

        // ---------- BUBBLE SORT ----------
        for (int i = 0; i < vetor1.length - 1; i++) {
            for (int j = 0; j < vetor1.length - 1 - i; j++) {

                if (vetor1[j] > vetor1[j + 1]) {

                    int aux = vetor1[j];
                    vetor1[j] = vetor1[j + 1];
                    vetor1[j + 1] = aux;

                }
            }
        }

        System.out.println("Bubble Sort:");
        System.out.println(Arrays.toString(vetor1));


        // ---------- SELEÇÃO DIRETA ----------
        for (int i = 0; i < vetor2.length - 1; i++) {

            int menor = i;

            for (int j = i + 1; j < vetor2.length; j++) {

                if (vetor2[j] < vetor2[menor]) {
                    menor = j;
                }

            }

            int temp = vetor2[i];
            vetor2[i] = vetor2[menor];
            vetor2[menor] = temp;

        }

        System.out.println("Seleção Direta:");
        System.out.println(Arrays.toString(vetor2));


        // ---------- INSERÇÃO DIRETA ----------
        for (int i = 1; i < vetor3.length; i++) {

            int aux = vetor3[i];
            int j;

            for (j = i - 1; j >= 0 && vetor3[j] > aux; j--) {
                vetor3[j + 1] = vetor3[j];
            }

            vetor3[j + 1] = aux;
        }

        System.out.println("Inserção Direta:");
        System.out.println(Arrays.toString(vetor3));

    }
}







