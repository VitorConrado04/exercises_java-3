import java.util.Scanner;

public class Ex6 {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Quantos números quer digitar? ");
        int n = leitor.nextInt();
        int[] vetor = new int[n];

        for(int i = 0; i < vetor.length; i++) {
            System.out.print("Digite o valor da posição " + i + ": ");
            vetor[i] = leitor.nextInt();
        }

        System.out.println("O maior número do vetor é: " +maior(vetor));
        System.out.println("O menor número do vetor é: "+menor(vetor));
        System.out.println("A média entre o maior e o menor é: "+mediaEntreMaiorMenor(vetor));
    }

    public static int maior(int[] vetor) {
        int maior = vetor[0];
        for(int i = 1; i < vetor.length; i++) {
            maior = Math.max(maior, vetor[i]);
        }
        return maior;
    }

    public static int menor(int[] vetor) {
        int menor = vetor[0];
        for(int i = 1; i < vetor.length; i++) {
            menor = Math.min(menor, vetor[i]);
        }
        return menor;
    }

    public static double mediaEntreMaiorMenor(int[] vetor) {
        return (maior(vetor) + menor(vetor)) / 2.0;
    }
}
