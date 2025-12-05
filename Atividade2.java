import java.util.Scanner;

public class Atividade2 {
    public static void main(String[] args) {

        Scanner SC = new Scanner(System.in);

        //Entrada da temperatura em celsius


        System.out.print("Digite a temperatura em celsius:");

        double celsius = sc.nextDouble();

        double fahrenheit = (celsius*9/5)+32;

        double kelvin = celsius+273.15;

        //saida formatada

        System.out.println("\n--Conversao de temperaturas ---");

        System.out.printf("Temperatura em Celsius:%.2f°C%n",celsius);

        System.out.printf("Temperatura em Fahrenheit :%.2f° C%n",fahrenheit);

        System.out.printf("Temperatura em kelvin:%.2f%n", kelvin);

        sc.close();

    }
}
