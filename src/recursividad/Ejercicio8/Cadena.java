package src.recursividad.Ejercicio8;

public class Cadena {

    public static String copiar(String texto) {

        if (texto.length() == 0) {
            return "";
        }

        char letra = texto.charAt(0);

        return letra + copiar(texto.substring(1));
    }

}