package codigo26;

import java.util.Scanner;

public class Codigo26 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Escriba la nota del estudiante");
        double nota = input.nextDouble();

        evaluarNota(nota);
    }

    public static void evaluarNota(double nota) {
        if (nota < 0 || nota > 5.0) {
            System.out.println("Nota fuera de rango (debe estar entre 0.0 y 5.0)");
        } else if (nota >= 3.0) {
            System.out.println("aprobado");
        } else {
            System.out.println("reprobado");
        }
    }
}