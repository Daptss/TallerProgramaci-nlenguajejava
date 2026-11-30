package codigo7;

import java.util.Scanner;

public class Codigo7 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Ingrese grados celsius");
        double celsius = input.nextDouble();

        convertirAFahrenheit(celsius);
    }

    public static void convertirAFahrenheit(double celsius) {
        double fahrenheit = (celsius * 1.8) + 32;
        System.out.println("La temperatura en grados Fahrenheit es: " + fahrenheit);
    }
}