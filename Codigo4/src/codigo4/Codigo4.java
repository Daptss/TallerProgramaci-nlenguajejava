package codigo4;

import java.util.Scanner;

public class Codigo4 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Ingrese el radio del circulo");
        double radio = input.nextDouble();

        calcularArea(radio);
    }

    public static void calcularArea(double radio) {
        double area = radio * radio * 3.1416;
        System.out.println("El area en metros cuadrados del circulo es: " + area);
    }
}