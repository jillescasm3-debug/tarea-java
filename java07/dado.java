package java07;

// Clase Dado
public class Dado {
    private int valor;

    public void tirar() {
        valor = 1 + (int)(Math.random() * 6);
    }

    public void imprimir() {
        System.out.println("El valor del dado es: " + valor);
    }

    public int retornarValor() {
        return valor;
    }
}
class JuegoDeDados {
    private Dado dado1, dado2, dado3;

    public JuegoDeDados() {
        dado1 = new Dado();
        dado2 = new Dado();
        dado3 = new Dado();
    }

    public void jugar() {
        dado1.tirar();
        dado1.imprimir();

        dado2.tirar();
        dado2.imprimir();

        dado3.tirar();
        dado3.imprimir();

        int v1 = dado1.retornarValor();
        int v2 = dado2.retornarValor();
        int v3 = dado3.retornarValor();

        if (v1 == v2 && v1 == v3) {
            System.out.println("Ganó");
        } else {
            System.out.println("Perdió");
        }
    }

    public static void main(String[] ar) {
        JuegoDeDados j = new JuegoDeDados();
        j.jugar();
    }
}