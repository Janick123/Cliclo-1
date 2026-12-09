import java.util.Scanner;

public class Ejercicio32 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int vendedores;
        int grupos;
        int venta;
        int suma;
        int validos;
        int rechazados;
        int mayor;
        int menor;

        double promedio;
        String clasificacion;
        char opcion;

        do {

            System.out.print("Ingrese la cantidad de vendedores: ");
            vendedores = leer.nextInt();

            grupos = vendedores / 8;

            suma = 0;
            validos = 0;
            rechazados = 0;
            mayor = 100;
            menor = 5000;

            for (int grupo = 1; grupo <= grupos; grupo++) {

                System.out.println("\nGRUPO " + grupo);

                for (int i = 1; i <= 8; i++) {

                    System.out.print("Ingrese total vendido ($100 - $5000): ");
                    venta = leer.nextInt();

                    while (venta < 100 || venta > 5000) {
                        System.out.println("Dato inválido. Ingrese nuevamente.");
                        rechazados++;
                        System.out.print("Venta: ");
                        venta = leer.nextInt();
                    }

                    validos++;
                    suma += venta;

                    if (venta > mayor) {
                        mayor = venta;
                    }

                    if (venta < menor) {
                        menor = venta;
                    }

                    if (venta >= 4000) {

                        if (venta >= 4500) {
                            clasificacion = "Excelente";
                        } else {
                            clasificacion = "Muy Buena";
                        }

                    } else if (venta >= 3000) {
                        clasificacion = "Buena";
                    } else if (venta >= 2000) {
                        clasificacion = "Regular";
                    } else {
                        clasificacion = "Deficiente";
                    }

                    switch (venta / 1000) {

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

            promedio = (double) suma / validos;

            System.out.println("\n===== INFORME FINAL =====");
            System.out.println("Total procesado: " + vendedores);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio de ventas: " + promedio);
            System.out.println("Mayor venta: " + mayor);
            System.out.println("Menor venta: " + menor);

            if (promedio >= 4000) {
                System.out.println("Clasificacion Final: EXCELENTE");
            } else if (promedio >= 3000) {
                System.out.println("Clasificacion Final: BUENA");
            } else if (promedio >= 2000) {
                System.out.println("Clasificacion Final: REGULAR");
            } else {
                System.out.println("Clasificacion Final: DEFICIENTE");
            }

            System.out.print("\n¿Desea procesar nuevamente? (S/N): ");
            opcion = leer.next().charAt(0);

        } while (opcion == 'S' || opcion == 's');

        leer.close();
    }
}