package codigo6;

import java.util.Scanner;

public class Codigo6 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Ingrese la base");
        int base = input.nextInt();

        System.out.println("Ingrese la altura");
        int altura = input.nextInt();

        calcularPerimetro(base, altura);
    }

    public static void calcularPerimetro(int base, int altura) {
        int perimetro = 2 * (base + altura);
        System.out.println("El perimetro del rectangulo es de: " + perimetro);
    }
}