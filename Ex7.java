import java.util.Scanner;

public class Ex7 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("Digite um número para obter seu fatorial: ");
        int numero = leitor.nextInt();
        System.out.println("O fatorial desse número é: " + calcularFatorial(numero));
    }

    public static int calcularFatorial(int numero){
        int fatorial = 1;
        for (int i = numero; i >= 1; i--){
            fatorial *= i;
        }
        return fatorial;
    }
}
