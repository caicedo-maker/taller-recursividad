package src.recursividad.Ejercicio2;

public class Invertido {
    
    public static int invertir(int n, int invertido) {

        if (n == 0) {
            return invertido;
        }

        int digito = n % 10;

        int nuevoInvertido =  invertido * 10 + digito;

        return invertir( n / 10, nuevoInvertido);
    }
}
