package java10;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CuadradoNumero2 {

    public static void limpiar() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void main(String[] ar) {
        Scanner teclado = new Scanner(System.in);
        int num;

        try {
            limpiar();

            System.out.print("Ingrese un valor entero: ");
            num = teclado.nextInt();

            limpiar();

            int cuadrado = num * num;

            System.out.println("El cuadrado de " + num + " es " + cuadrado);

        } catch (InputMismatchException ex) {
            limpiar();
            System.out.println("Debe ingresar obligatoriamente un número entero.");
        }
    }
}