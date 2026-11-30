package codigo19;

import java.util.Scanner;

public class Codigo19 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Escriba la distancia en km");
        double distancia = input.nextDouble();

        System.out.println("Escriba el tiempo en horas");
        double tiempo = input.nextDouble();

        calcularVelocidad(distancia, tiempo);
    }

    public static void calcularVelocidad(double distancia, double tiempo) {
        double velocidad = distancia / tiempo;
        System.out.println("La velocidad en Kilometros/hora es de: " + velocidad);
    }
}