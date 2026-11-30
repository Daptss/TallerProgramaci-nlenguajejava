package codigo8;

import java.util.Scanner;

public class Codigo8 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Ingrese temperatura en grados Fahrenheit");
        double fahrenheit = input.nextDouble();

        convertirACelsius(fahrenheit);
    }

    public static void convertirACelsius(double fahrenheit) {
        double celsius = (fahrenheit - 32) / 1.8;
        System.out.println("La temperatura en grados Celsius es de: " + celsius);
    }
}