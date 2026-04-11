package src.recursividad.Ejercicio12;

public class SumaMatriz {
    public static int sumar(int[][] matriz, int fila, int columna) {

        int filas = matriz.length;
        int columnas = matriz[0].length;

        if (fila == filas) {
            return 0;
        }

        if (columna == columnas) {
            return sumar(matriz, fila + 1, 0);
        }

        int valor = matriz[fila][columna];

        return valor + sumar(matriz, fila, columna + 1);
    }
}
