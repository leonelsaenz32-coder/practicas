import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Menú:");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.print("Elige una opción: ");
        int opcion = sc.nextInt();

        System.out.print("Ingresa el primer número: ");
        double a = sc.nextDouble();

        System.out.print("Ingresa el segundo número: ");
        double b = sc.nextDouble();

        switch (opcion) {
            case 1:
                System.out.println("Resultado: " + sumar(a, b));
                break;
            case 2:
                System.out.println("Resultado: " + restar(a, b));
                break;
            default:
                System.out.println("Opción no válida");
        }
    }

    public static double sumar(double x, double y) {
        return x + y;
    }

    public static double restar(double x, double y) {
        return x - y;
    }
}