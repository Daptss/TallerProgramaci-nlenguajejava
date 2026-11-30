package codigo16;

import java.util.Scanner;

public class Codigo16 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Ingrese capital");
        double capital = input.nextDouble();

        System.out.println("Ingrese tasa anual");
        double tasaAnual = input.nextDouble();

        System.out.println("Ingrese tiempo en años");
        double tiempo = input.nextDouble();

        calcularInteres(capital, tasaAnual, tiempo);
    }

    public static void calcularInteres(double capital, double tasaAnual, double tiempo) {
        double interes = (capital * tasaAnual * tiempo) / 100.0;
        System.out.println("El interes generado es de: " + interes);
    }
}
