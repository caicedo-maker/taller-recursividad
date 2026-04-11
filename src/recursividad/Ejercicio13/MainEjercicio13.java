package src.recursividad.Ejercicio13;

//BIG O(c^n)

public class MainEjercicio13 {
      public static void main(String[] args) {

        int limite = 6;

        System.out.println("serie de fibonacci:");

        for (int i = 0; i <= limite; i++) {

            int resultado = SerieFibonacci.fib(i);

            System.out.println(resultado + " ");
        }

    }
}
