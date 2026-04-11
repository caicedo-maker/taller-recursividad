package src.recursividad.Ejercicio1;

// BIG O(n)

public class Main {

    public static void main(String[] args) {

        int numero = 5;

        long resultado =  Factorial.calcularFactorial(numero);
               
        System.out.println("Numero: " + numero);
        System.out.println("Factorial: " + resultado);

    }

}