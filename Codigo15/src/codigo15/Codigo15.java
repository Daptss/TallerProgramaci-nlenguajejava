package codigo15;

import java.util.Scanner;

public class Codigo15 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        double numeroPi = 3.1416;

        System.out.println("Ingrese el radio");
        double radio = input.nextDouble();

        System.out.println("Ingrese la altura");
        double altura = input.nextDouble();

        calcularVolumen(radio, altura, numeroPi);
    }

    public static void calcularVolumen(double radio, double altura, double numeroPi) {
        double volumen = numeroPi * radio * radio * altura;
        System.out.println("El volumen del cilindro es de: " + volumen);
    }
}