package codigo11;

import java.util.Scanner;

public class Codigo11 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Ingrese nota1");
        double nota1 = input.nextDouble();

        System.out.println("Ingrese nota2");
        double nota2 = input.nextDouble();

        System.out.println("Ingrese nota3");
        double nota3 = input.nextDouble();

        calcularPromedio(nota1, nota2, nota3);
    }

    public static void calcularPromedio(double nota1, double nota2, double nota3) {
        double promedio = (nota1 + nota2 + nota3) / 3;
        System.out.println("El promedio de las 3 notas es de: " + promedio);
    }
}