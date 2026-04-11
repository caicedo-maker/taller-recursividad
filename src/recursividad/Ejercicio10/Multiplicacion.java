package src.recursividad.Ejercicio10;

public class Multiplicacion {
     public static int multiplicar(int a, int b) {

        if (b == 0) {
            return 0;
        }

        int suma = a;

        return suma + multiplicar(a, b - 1);
    }
}
