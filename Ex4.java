import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("Digite um número para verificar se é par ou ímpar:  ");
        int numero = leitor.nextInt();
        isPar(numero);
    }
    public static int isPar(int numero){
        if (numero % 2 == 0){
            System.out.println("O número é par!");
        }
        else {
            System.out.println("O número é ímpar!");
        }
        return numero;
    }
}
