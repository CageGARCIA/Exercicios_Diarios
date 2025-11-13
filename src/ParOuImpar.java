import java.util.Scanner;
public class ParOuImpar {
    public static void main(String[] args) {
        //O programa verifica se um número digitado pelo usuario é par ou impar.

        Scanner input = new Scanner(System.in);
        int num;
        System.out.println("Digite um número:");
        num= input.nextInt();

        if (num % 2==0){
            System.out.println("É um número par.");
        }else{
            System.out.println("É impar.");
        }

    }
}
