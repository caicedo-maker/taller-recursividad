package src.recursividad.Ejercicio3;

public class Sumatoria {
      public static double suma(int n) {

        if (n == 1) {
            return 1;
        }

        return (1.0 / n) + suma(n - 1);
    }
}
