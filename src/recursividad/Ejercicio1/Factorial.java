package src.recursividad.Ejercicio1;

public class Factorial {

    public static long calcularFactorial(int n) {

        if (n == 0) {
            return 1;
        }

        return n * calcularFactorial(n - 1);
    }

}