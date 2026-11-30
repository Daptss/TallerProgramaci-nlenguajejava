package codigo22;

import java.util.Scanner;

public class Codigo22 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Ingrese edad");
        int edad = input.nextInt();

        verificarEdad(edad);
    }

    public static void verificarEdad(int edad) {
        if (edad < 0) {
            System.out.println("La edad no puede ser negativa");
        } else if (edad >= 18) {
            System.out.println("Eres mayor de edad");
        } else {
            System.out.println("Eres menor de edad");
        }
    }
}