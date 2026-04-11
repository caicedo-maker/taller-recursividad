package src.recursividad.Ejercicio12;

//BIG O(n^2)

public class MainEjercicio12 {
      public static void main(String[] args) {

        int[][] matriz = {
            {7, 7}, {7, 7}
        };

        int resultado = SumaMatriz.sumar(matriz, 0, 0);

        System.out.println("Matriz:");

        for (int i = 0; i < matriz.length; i++) {

            for (int j = 0; j < matriz[i].length; j++) {

                System.out.print(matriz[i][j] + " ");
            }       
            System.out.println();
        }

        System.out.println("Suma total: " + resultado);

    }

}
