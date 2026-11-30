package codigo14;

import java.util.Scanner;

public class Codigo14 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Escriba la medida de un lado");
        double lado = input.nextDouble();

        calcularVolumen(lado);
    }

    public static void calcularVolumen(double lado) {
        double volumen = lado * lado * lado;
        System.out.println("El volumen del cubo es de: " + volumen);
    }
}
