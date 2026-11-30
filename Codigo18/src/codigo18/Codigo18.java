package codigo18;

import java.util.Scanner;

public class Codigo18 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Ingrese el peso en kg");
        double peso = input.nextDouble();

        System.out.println("Ingrese la altura en metros");
        double altura = input.nextDouble();

        calcularIMC(peso, altura);
    }

    public static void calcularIMC(double peso, double altura) {
        double imc = peso / Math.pow(altura, 2);
        System.out.println("El IMC seria de: " + imc);
    }
}