import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("Método principal");
        System.out.println("Digite o primeiro número: ");
        int n1 = leitor.nextInt();
        System.out.println("Digite o segundo número: ");
        int n2 = leitor.nextInt();
        System.out.println("O maior número é: "+EncontrarMax(n1,n2));

    }
    public static int EncontrarMax (int n1, int n2){
        int maior = Math.max(n1,n2);
        return maior;
    }
}
