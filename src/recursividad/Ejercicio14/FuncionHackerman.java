package src.recursividad.Ejercicio14;

public class FuncionHackerman {
     public static int ackermann(int m, int n) {

        //si m = 0
        if (m == 0) {
            return n + 1;
        }

        //si m > 0 y n = 0
        if (m > 0 && n == 0) {
            return ackermann(m - 1, 1);
        }

        //si m > 0 y n > 0
        return ackermann(
                m - 1,
                ackermann(m, n - 1)
        );
    }
}
