package src.recursividad.Ejercicio9;

public class CalcularCociente {
    public static int dividir(int dividendo, int divisor) {

        if (dividendo < divisor) {
            return 0;
        }

        return 1 + dividir(dividendo - divisor, divisor);
    }
}
