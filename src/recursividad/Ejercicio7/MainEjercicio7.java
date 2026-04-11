package src.recursividad.Ejercicio7;

//BIG O(log n)

public class MainEjercicio7 {
    public static void main(String[] args) {

        int m = 40;
        int n = 20;

        int resultado = CalcularMCD.calcular(m, n);

        System.out.println("Numero 1: " + m);
        System.out.println("Numero 2: " + n);
        System.out.println("el maximo comun divisor de m y n es : " + resultado);

    }
}
