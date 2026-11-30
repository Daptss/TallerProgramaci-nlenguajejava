package codigo3;

import java.util.Scanner;

public class Codigo3 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Escriba la base");
        int base = input.nextInt();

        System.out.println("Escriba la altura");
        int altura = input.nextInt();

        calcularArea(base, altura);
    }

    public static void calcularArea(int base, int altura) {
        int area = base * altura;
        System.out.println("El area en metros cuadrados del rectángulo es de: " + area);
    }
}