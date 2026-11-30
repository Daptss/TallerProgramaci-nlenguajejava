package codigo30;

import java.util.Scanner;

public class Codigo30 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Escriba la temperatura en grados celsius");
        int celsius = input.nextInt();

        clasificarTemperatura(celsius);
    }

    public static void clasificarTemperatura(int celsius) {
        if (celsius < 0) {
            System.out.println("Es congelado");
        } else if (celsius < 21) {
            System.out.println("Es frio");
        } else if (celsius < 30) {
            System.out.println("Es templado");
        } else {
            System.out.println("Es caliente");
        }
    }
}

