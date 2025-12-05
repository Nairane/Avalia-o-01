import java.util.Scanner;

public class atividade1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] notas = new double[8];

        //Entrada das notas

        for (int i = 0; i < 8; i++) {

            System.out.print("Digite a nota" + (i + 1) + ":");

            notas[i] = sc.nextDouble();

            // calculo das medias semestrais


        }

        double bimestre1 = (notas[0] + notas[1]) / 2;
        double bimestre2 = (notas[2] + notas[3]) / 2;
        double bimestre3 = (notas[4] + notas[5] / 2);
        double bimestre4 = (notas[6] + notas[7]) / 2;

        //calculo das medias semestrais

        double semestre1 = (bimestre1 + bimestre2) / 2;
        double semestre2 = (bimestre3 + bimestre4) / 2;


        //media final

        double mediafinal = (semestre1 + semestre2) / 2;

        // Saida formatada

        System.out.println("\n---Resultados---");

        System.out.printf("1°Bimestre: %.2f%n", bimestre1);

        System.out.printf("2°Bimestre: %.2f%n", bimestre2);

        System.out.printf("1°Bimestre: %.2f%n", semestre1);

        System.out.printf("------------------");

        System.out.printf("3°Bimestre: %.2f%n", bimestre3);

        System.out.printf("2°)Bimestre: %.2f%n", semestre2);

        System.out.printf("2°semestre: %.2f%n", semestre2);

        System.out.println("-------------------");

        System.out.printf("media final: %.2f%n", mediafinal);

        sc.close();
    }
}










