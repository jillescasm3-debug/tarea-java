package java11;

public class Operacion {
    protected int valor1;
    protected int valor2;
    protected int resultado;

    public Operacion(int valor1, int valor2) {
        this.valor1 = valor1;
        this.valor2 = valor2;
    }

    public void operar() {
    }

    public void imprimir() {
        System.out.println("Resultado: " + resultado);
    }
}