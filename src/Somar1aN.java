import java.util.Scanner;

public class Somar1aN {
    //O programa deve calcular a soma de 1 até o número que o usuario digitar.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n;
        int sum=0;

        System.out.println("Digite um número:");
        n= input.nextInt();

        for (int i=0;i<=n;i++) {
            sum = ((1 + n) * n) / 2;
        }
        System.out.printf("A soma dos %d números é %d",n,sum);
    }
}
