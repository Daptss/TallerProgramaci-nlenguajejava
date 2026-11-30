package codigo21;

import java.util.Scanner;

public class Codigo21 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Ingrese numero entero");
        int numeroEntero = input.nextInt();

        evaluarNumero(numeroEntero);
    }

    public static void evaluarNumero(int numeroEntero) {
        if (numeroEntero > 0) {
            System.out.println("El numero es positivo");
        } else if (numeroEntero < 0) {
            System.out.println("El numero es negativo");
        } else {
            System.out.println("El numero es cero");
        }
    }
}