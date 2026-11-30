package codigo24;

import java.util.Scanner;

public class Codigo24 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Escribir temperatura en grados celsius");
        int celsius = input.nextInt();

        evaluarAlerta(celsius);
    }

    public static void evaluarAlerta(int celsius) {
        if (celsius >= 35) {
            System.out.println("Alerta temperatura alta");
        } else {
            System.out.println("Temperatura normal");
        }
    }
}