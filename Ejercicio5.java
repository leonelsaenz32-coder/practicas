import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        int cantidadVentas = capturarVentas();
        double total = calcularTotal();
        double promedio = calcularPromedio(total, cantidadVentas);

        System.out.println("Total vendido: $" + total);
        System.out.println("Promedio de ventas: $" + promedio);
        System.out.println("Número de ventas: " + cantidadVentas);
    }

    static double totalVentas = 0;
    static int contadorVentas = 0;

    public static int capturarVentas() {
        Scanner sc = new Scanner(System.in);
        double venta;

        do {
            System.out.print("Ingresa una venta (-1 para terminar): ");
            venta = sc.nextDouble();

            if (venta != -1) {
                totalVentas += venta;
                contadorVentas++;
            }
        } while (venta != -1);

        return contadorVentas;
    }

    public static double calcularTotal() {
        return totalVentas;
    }

    public static double calcularPromedio(double total, int cantidad) {
        if (cantidad == 0) {
            return 0;
        }
        return total / cantidad;
    }
}