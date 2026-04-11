package src.recursividad.Ejercicio6;

//BIG O(n)

public class MainEjercicio6 {

    public static void main(String[] args) {

        int base = 4;
        int exponente = 4;

        int resultado = CalcularPotencia.calcular(base, exponente);

        System.out.println("Base: " + base);
        System.out.println("Exponente: " + exponente);
        System.out.println("Resultado: " + resultado);

    }

}