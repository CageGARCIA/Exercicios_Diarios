import java.util.Scanner;

public class ConverterGraus {
    public static void main(String[] args) {
        //O comando pede ao usuario os graus em Celcius para retornar em Fanrenheit.
        Scanner input = new Scanner(System.in);
        double celcius;
        double fanrenheit;

        System.out.println("Digite os graus em celcius:");
        celcius= input.nextInt();

        fanrenheit=(celcius*9/5)+32;

        System.out.println("Em fanrenheit: "+fanrenheit);

    }
}
