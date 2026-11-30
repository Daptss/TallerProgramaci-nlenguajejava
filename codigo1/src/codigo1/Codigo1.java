package codigo1;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Codigo1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Usa punto (.) como separador decimal sin depe34nder del idioma del sistema
        input.useLocale(Locale.US);

        double numero1 = leerNumero(input, "Escriba primer número (use punto para decimales, ej. 2.5):");
        double numero2 = leerNumero(input, "Escriba el segundo número (use punto para decimales, ej. 4.2):");

        suma(numero1, numero2);
    }

    public static double leerNumero(Scanner input, String mensaje) {
        while (true) {
            System.out.println(mensaje);
            try {
                double valor = input.nextDouble();
                input.nextLine(); // Limpia el salto de línea pendiente
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("Error: Entrada inválida. Escriba un número válido (ej. 10 o 10.5).");
                input.nextLine(); // Limpia la entrada incorrecta para evitar un bucle infinito
            }
        }
    }

    public static void suma(double numero1, double numero2) {
        double resultado = numero1 + numero2;
        System.out.println("La suma es: " + resultado);
    }
}
