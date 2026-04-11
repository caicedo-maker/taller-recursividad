package src.recursividad.Ejercicio11;

public class SumaArreglo {
     public static int sumar(int[] arreglo, int n) {

        if (n == 0) {
            return 0;
        }

        int ultimo = arreglo[n - 1];

        return ultimo + sumar(arreglo, n - 1);
    }
}
