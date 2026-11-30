package codigo10;

import java.util.Scanner;

public class Codigo10 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Ingrese la cantidad de horas");
        double horas = input.nextDouble();

        convertirAMinutos(horas);
        convertirASegundos(horas);
    }

    public static void convertirAMinutos(double horas) {
        double minutos = horas * 60;
        System.out.println("La cantidad de minutos es de: " + minutos);
    }

    public static void convertirASegundos(double horas) {
        double segundos = horas * 60 * 60;
        System.out.println("La cantidad de segundos es de: " + segundos);
    }
}