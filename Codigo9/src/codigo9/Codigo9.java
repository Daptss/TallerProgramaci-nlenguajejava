package codigo9;

import java.util.Scanner;

public class Codigo9 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Ingrese la cantidad de metros");
        double metros = input.nextDouble();

        convertirACentimetros(metros);
    }

    public static void convertirACentimetros(double metros) {
        double centimetros = metros * 100;
        System.out.println("La cantidad de centimetros seria: " + centimetros);
    }
}