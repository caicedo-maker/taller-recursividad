package src.recursividad.Ejercicio9;

//BIG O(n)

public class MainEjercicio9 {
     public static void main(String[] args) {

        int dividendo = 10;
        int divisor = 3;

        int resultado = CalcularCociente.dividir(dividendo, divisor);

        System.out.println("Dividendo: " + dividendo);
        System.out.println("Divisor: " + divisor);
        System.out.println("el cociente de la division entera es: " + resultado);

    }
}
