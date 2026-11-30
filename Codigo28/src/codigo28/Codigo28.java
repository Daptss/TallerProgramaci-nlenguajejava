package codigo28;

import java.util.Scanner;

public class Codigo28 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Cual es tu edad");
        int edad = input.nextInt();

        comprobarAcceso(edad);
    }

    public static void comprobarAcceso(int edad) {
        if (edad < 0) {
            System.out.println("La edad no puede ser negativa");
        } else if (edad >= 18) {
            System.out.println("dejar pasar");
        } else {
            System.out.println("no dejar pasar");
        }
    }
}