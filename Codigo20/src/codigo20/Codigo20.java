package codigo20;

import java.util.Scanner;

public class Codigo20 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Ingrese valor de variable A");
        double a = input.nextDouble();

        System.out.println("Ingrese el valor de variable B");
        double b = input.nextDouble();

        intercambiarValores(a, b);
    }

    public static void intercambiarValores(double a, double b) {
        double temp = a;
        a = b;
        b = temp;

        System.out.println("El nuevo valor de la variable A es de: " + a);
        System.out.println("El nuevo valor de la variable B es de: " + b);
    }
}