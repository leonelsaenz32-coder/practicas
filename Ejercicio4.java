import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        double calificacion = obtenerCalificacionValida();
        System.out.println("Calificación válida: " + calificacion);
    }

    public static double obtenerCalificacionValida() {
        Scanner sc = new Scanner(System.in);
        double cal;

        do {
            System.out.print("Ingresa una calificación (0 - 100): ");
            cal = sc.nextDouble();
        } while (cal < 0 || cal > 100);

        return cal;
    }
}