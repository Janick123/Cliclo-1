import java.util.Scanner;

public class APE_10 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int clientes;
        int opcion;
        int cantidad;
        float precio = 0.0f;
        float totalPagar;
        float totalRecaudado = 0;
        String nombre;

        System.out.print("Ingrese la cantidad de clientes: ");
        clientes = leer.nextInt();
        leer.nextLine();

        for (int i = 1; i <= clientes; i++) {

            System.out.println("\nCliente #" + i);

            System.out.print("Ingrese el nombre del cliente: ");
            nombre = leer.nextLine();

            do {
                System.out.println("\nSeleccione el producto:");
                System.out.println("1. Café ($1.50)");
                System.out.println("2. Sándwich ($2.50)");
                System.out.println("3. Jugo natural ($2.00)");
                System.out.print("Opción: ");
                opcion = leer.nextInt();

                switch (opcion) {
                    case 1:
                        precio = 1.50f;
                        break;
                    case 2:
                        precio = 2.50f;
                        break;
                    case 3:
                        precio = 2.00f;
                        break;
                    default:
                        System.out.println("Error: producto inválido. Intente nuevamente.");
                }

            } while (opcion < 1 || opcion > 3);

            System.out.print("Ingrese la cantidad de productos: ");
            cantidad = leer.nextInt();
            leer.nextLine();

            totalPagar = precio * cantidad;

            System.out.println("Cliente: " + nombre);
            System.out.println("Valor a pagar: $" + totalPagar);

            totalRecaudado += totalPagar;
        }

        System.out.println("\nTotal recaudado por la cafetería: $" + totalRecaudado);

        leer.close();
    }
}