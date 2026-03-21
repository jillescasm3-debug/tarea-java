package java10;

import java.util.Scanner;

public class CuadradoNumero {

    public static int cuadrado(int n) {
        if (n == 0) {
            return 0; // caso base
        } else {
            return cuadrado(n - 1) + (2 * n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int num;

        System.out.print("Ingrese un valor entero: ");
        num = teclado.nextInt();

        System.out.print("El cuadrado de " + num + " es " + cuadrado(num));
    }
}

