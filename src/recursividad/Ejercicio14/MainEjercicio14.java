package src.recursividad.Ejercicio14;

public class MainEjercicio14 {
      public static void main(String[] args) {

        int m = 3; //no valores mayores a 3
        int n = 6; 

        int resultado = FuncionHackerman.ackermann(m, n);

        System.out.println("valor m: " + m);
        System.out.println("valor n: " + n);
        System.out.println("el resultado de la funcion Ackermann para m y n es: " + resultado);

    }
}
