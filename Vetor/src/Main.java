import java.util.Scanner;

void main(){
    Scanner sc = new Scanner(System.in);
    int vetor[] = new int[10]; // criação do vetor
    for (int i = 0; i < vetor.length; i++){
        System.out.println("Insira o " + (i+1) + " número: ");
        vetor[i] = sc.nextInt();
    }


    //mostra os elementos do vetor
    for(int i=0; i<vetor.length; i++){
        System.out.print(vetor[i] + " ");
    }


    //soma dos pares e impares em um vetor
    int somapar = 0;
    int somaimpar = 0;
    for (int i =0; i< vetor.length; i++){
        if(vetor[i] % 2 == 0){
            somapar +=vetor[i];

        }
        else{
            somaimpar +=vetor[i];

        }
    }


    //soma entre índices
    int soma_indices = 0 ;
    System.out.println("Digite o primeiro índice (de 0 a 9): ");
    int primeiro = sc.nextInt();

    System.out.println("Digite o segundo índice (de 0 a 9 e diferente do primeiro índice): ");
    int segundo = sc.nextInt();

    for (int i = primeiro; i <= segundo; i++) {
        soma_indices = soma_indices + vetor[i];
    }

    System.out.println("Vetor gerado:");
    for (int i = 0; i < vetor.length; i++) {
        System.out.print(vetor[i] + " ");

    }
    System.out.println("\nSoma dos números pares: " + somapar +
            "\nSoma dos números ímpares: " + somaimpar + "\nsoma entre os ídices: " + primeiro + " e " +
            segundo + ": " + soma_indices);


}







