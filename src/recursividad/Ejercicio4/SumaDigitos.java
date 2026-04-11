package src.recursividad.Ejercicio4;

public class SumaDigitos {

    public static int sumar(int numero) {
        if (numero == 0) {
            return 0;
        }

        int digito = numero % 10;

        return digito + sumar(numero / 10);
    }

}