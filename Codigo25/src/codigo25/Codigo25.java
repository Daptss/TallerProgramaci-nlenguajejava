package codigo25;

import java.util.Scanner;

public class Codigo25 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Ingrese numero entero");
        int numero = input.nextInt();

        evaluarParidad(numero);
    }

    public static void evaluarParidad(int numero) {
        if (numero % 2 == 0) {
            System.out.println("Tu numero es par");
        } else {
            System.out.println("Tu numero es impar");
        }
    }
}