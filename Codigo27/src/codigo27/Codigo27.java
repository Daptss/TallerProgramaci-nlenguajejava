package codigo27;

import java.util.Scanner;

public class Codigo27 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Ingrese el primer numero");
        int numero1 = input.nextInt();

        System.out.println("Ingrese el segundo numero");
        int numero2 = input.nextInt();

        compararNumeros(numero1, numero2);
    }

    public static void compararNumeros(int numero1, int numero2) {
        if (numero1 > numero2) {
            System.out.println("El primer numero es mayor que el segundo numero");
        } else if (numero1 == numero2) {
            System.out.println("Los dos numeros son iguales");
        } else {
            System.out.println("El segundo numero es mayor que el primer numero");
        }
    }
}