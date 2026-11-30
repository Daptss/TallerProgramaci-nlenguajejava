package codigo2;

import java.util.Scanner;

public class Codigo2 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int base = 0;
        int altura = 0;

        System.out.println("Escriba base");
        base = input.nextInt();

        System.out.println("Escriba altura");
        altura = input.nextInt();

        calcularArea(base, altura);
    }

    public static void calcularArea(int base, int altura) {
        double area = (base * altura) / 2.0;
        System.out.println("El area del triangulo en metros cuadrados es: " + area);
    }
}