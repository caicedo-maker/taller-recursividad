package src.recursividad.Ejercicio6;

public class CalcularPotencia {
     public static int calcular(int base, int exponente) {

        if (exponente == 0) {
            return 1;
        }

        return base * calcular(base, exponente - 1);
    }
}
