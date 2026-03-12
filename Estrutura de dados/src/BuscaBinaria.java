public class BuscaBinaria {
    public static int buscabinaria(int[] vet, int alvo, int inicio, int fim ) {
        if (inicio > fim) {
            return -1; // nao encontrou
        }
        int meio = (inicio + fim)/2;
        if(vet [meio] == alvo){
            return meio; //encontrou
        }
        if (vet[meio]< alvo){
            return buscabinaria(vet, alvo, meio +1, fim);//busca na direita
        }
        else {
            return buscabinaria(vet,alvo,inicio,meio -1); //busca na esquerda
       }
    }

    public static void main(String[] args){
        int[] numeros = {3, 7, 10, 15, 21, 30, 42};

        int resultado = buscabinaria(numeros, 21,0, numeros.length-1);// deixa claro o numero que quer achar e ele mostra a posição
        System.out.println("Posição: " + resultado);
    }

}
