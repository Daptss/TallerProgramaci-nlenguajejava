package codigo5;

import java.util.Scanner;

public class Codigo5 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Escribir medida de un lado");
        int lado = input.nextInt();

        calcularPerimetro(lado);
    }

    public static void calcularPerimetro(int lado) {
        int perimetro = lado * 4;
        System.out.println("El perimetro del cuadrado es de: " + perimetro);
    }
}