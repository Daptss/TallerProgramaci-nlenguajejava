package codigo13;

import java.util.Scanner;

public class Codigo13 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Ingrese base mayor");
        double baseMayor = input.nextDouble();

        System.out.println("Ingrese base menor");
        double baseMenor = input.nextDouble();

        System.out.println("Ingrese altura");
        double altura = input.nextDouble();

        calcularArea(baseMayor, baseMenor, altura);
    }

    public static void calcularArea(double baseMayor, double baseMenor, double altura) {
        double area = ((baseMayor + baseMenor) * altura) / 2.0;
        System.out.println("El area del trapecio es de: " + area);
    }
}