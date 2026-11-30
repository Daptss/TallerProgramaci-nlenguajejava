package codigo29;

import java.util.Scanner;

public class Codigo29 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int tarifaBase = 5000;
        int tarifaExtra = 2000;

        System.out.println("Escribir cuantas horas estuvo");
        int tiempo = input.nextInt();

        calcularCobro(tiempo, tarifaBase, tarifaExtra);
    }

    public static void calcularCobro(int tiempo, int tarifaBase, int tarifaExtra) {
        if (tiempo < 0) {
            System.out.println("El tiempo no puede ser negativo");
        } else if (tiempo <= 2) {
            System.out.println("El precio a pagar seria de " + tarifaBase);
        } else {
            int totalPagar = tarifaBase + ((tiempo - 2) * tarifaExtra);
            System.out.println("El precio total a pagar seria de " + totalPagar);
        }
    }
}
