package src.recursividad.Ejercicio7;

public class CalcularMCD {
     public static int calcular(int m, int n) {

        if (n == 0) {
            return m;
        }

        return calcular(n, m % n);
    }

}
