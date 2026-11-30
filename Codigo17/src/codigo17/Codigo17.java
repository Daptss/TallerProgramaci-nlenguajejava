package codigo17;

import java.util.Scanner;

public class Codigo17 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Escriba el punto x1");
        double x1 = input.nextDouble();

        System.out.println("Escriba y1");
        double y1 = input.nextDouble();

        System.out.println("Escriba el punto x2");
        double x2 = input.nextDouble();

        System.out.println("Escriba el punto y2");
        double y2 = input.nextDouble();

        calcularDistancia(x1, y1, x2, y2);
    }

    public static void calcularDistancia(double x1, double y1, double x2, double y2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        double distancia = Math.sqrt((dx * dx) + (dy * dy));
        System.out.println("La distancia es de: " + distancia);
    }
}