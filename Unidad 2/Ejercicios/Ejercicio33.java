import java.util.Scanner;

public class Ejercicio33 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int productos;
        int grupos;
        int stock;
        int sumaStock;
        int validos;
        int rechazados;
        int mayor;
        int menor;

        double promedio;
        String clasificacion;
        char opcion;

        do {

            System.out.print("Ingrese la cantidad de productos: ");
            productos = entrada.nextInt();

            grupos = productos / 8;

            sumaStock = 0;
            validos = 0;
            rechazados = 0;
            mayor = 0;
            menor = 1000;

            for (int grupo = 1; grupo <= grupos; grupo++) {

                System.out.println("\nGRUPO " + grupo);

                for (int i = 1; i <= 8; i++) {

                    System.out.print("Ingrese el stock (0 - 1000): ");
                    stock = entrada.nextInt();

                    while (stock < 0 || stock > 1000) {
                        System.out.println("Dato inválido. Ingrese nuevamente.");
                        rechazados++;

                        System.out.print("Ingrese el stock: ");
                        stock = entrada.nextInt();
                    }

                    validos++;
                    sumaStock += stock;

                    if (stock > mayor) {
                        mayor = stock;
                    }

                    if (stock < menor) {
                        menor = stock;
                    }

                    if (stock >= 800) {

                        if (stock >= 900) {
                            clasificacion = "Stock Muy Alto";
                        } else {
                            clasificacion = "Stock Alto";
                        }

                    } else if (stock >= 500) {
                        clasificacion = "Stock Medio";
                    } else if (stock >= 200) {
                        clasificacion = "Stock Bajo";
                    } else {
                        clasificacion = "Stock Critico";
                    }

                    switch (stock / 200) {

                        case 5:
                        case 4:
                            System.out.println("Categoria A");
                            break;

                        case 3:
                            System.out.println("Categoria B");
                            break;

                        case 2:
                            System.out.println("Categoria C");
                            break;

                        case 1:
                            System.out.println("Categoria D");
                            break;

                        default:
                            System.out.println("Categoria E");
                    }

                    System.out.println("Clasificacion: " + clasificacion);
                }
            }

            promedio = (double) sumaStock / validos;

            System.out.println("\n========= INFORME FINAL =========");
            System.out.println("Total procesado: " + productos);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio de stock: " + promedio);
            System.out.println("Mayor stock: " + mayor);
            System.out.println("Menor stock: " + menor);

            if (promedio >= 800) {
                System.out.println("Clasificacion Final: STOCK ALTO");
            } else if (promedio >= 500) {
                System.out.println("Clasificacion Final: STOCK MEDIO");
            } else if (promedio >= 200) {
                System.out.println("Clasificacion Final: STOCK BAJO");
            } else {
                System.out.println("Clasificacion Final: STOCK CRITICO");
            }

            System.out.print("\n¿Desea procesar nuevamente? (S/N): ");
            opcion = entrada.next().charAt(0);

        } while (opcion == 'S' || opcion == 's');

        entrada.close();
    }
}