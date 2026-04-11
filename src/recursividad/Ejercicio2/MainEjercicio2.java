package src.recursividad.Ejercicio2;

// BIG O(log n)

public class MainEjercicio2 {

    public static void main(String[] args) {

        int numero = 123;

        int resultado = Invertido.invertir(numero, 0);

        System.out.println("numero original: " + numero);
        System.out.println("numero invertido: " + resultado);

    }

}