import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numPar = 0;
        int numImpar = 0;
        int[] array;
        int tamanho = 5;
        array = new int[tamanho];
        String listaPares = "";
        String listaImpares = "";

        System.out.println("Digite 5 números para preencher o array");

        for (int i = 0; i < tamanho; i++) {
            System.out.println("Digite o numéro para ocupar o espaço "+i+" no array: ");
            array[i] = scanner.nextInt();
        }
        for (int i = 0; i < tamanho; i++) {
            if(array[i] % 2 == 0) {
                numPar = numPar + 1;
                listaPares += array[i] + " ";
            }else  {
                numImpar = numImpar + 1;
                listaImpares += array[i] + " ";
            }

        }
        System.out.println("Números pares: " + numPar);
        System.out.println("Numéros impares: " + numImpar);
        System.out.println("Pares: " + listaPares);
        System.out.println("Impares: " + listaImpares);
        scanner.close();
    }
}