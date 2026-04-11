package src.recursividad.Ejercicio4;

// BIG O (log n)

public class MainEjercicio4 {

    public static void main(String[] args) {

        int numero = 888;

        int resultado = SumaDigitos.sumar(numero);

        System.out.println("Numero: " + numero);
        System.out.println("la suma de los digitos es: " + resultado);

    }

}