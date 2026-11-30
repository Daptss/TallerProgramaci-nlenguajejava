package codigo12;

import java.util.Scanner;

public class Codigo12 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        double valorHora = 7295;

        System.out.println("Ingresar horas trabajadas");
        double horasTrabajadas = input.nextDouble();

        calcularSalario(valorHora, horasTrabajadas);
    }

    public static void calcularSalario(double valorHora, double horasTrabajadas) {
        double salario = horasTrabajadas * valorHora;
        System.out.println("El salario seria: " + salario);
    }
}