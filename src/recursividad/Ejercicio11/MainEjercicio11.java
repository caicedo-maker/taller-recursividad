package src.recursividad.Ejercicio11;

//BIG O(n)

public class MainEjercicio11 {
     public static void main(String[] args) {

        int[] arreglo = {2, 4, 6, 8};

        int n = arreglo.length;

        int resultado = SumaArreglo.sumar(arreglo, n);

        System.out.print("Arreglo: ");

        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + " ");
        }

        System.out.println("\nla suma de los elementos del arreglo es: " + resultado);

    }
}
