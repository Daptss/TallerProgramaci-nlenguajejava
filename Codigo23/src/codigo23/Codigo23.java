package codigo23;

import java.util.Scanner;

public class Codigo23 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Ingrese precio");
        double precio = input.nextDouble();

        calcularDescuento(precio);
    }

    public static void calcularDescuento(double precio) {
        if (precio >= 150000) {
            double totalConDescuento = precio - (precio * 0.10);
            System.out.println("El precio aplicando el 10% de descuento seria: " + totalConDescuento);
        } else {
            System.out.println("El total seria: " + precio);
        }
    }
}