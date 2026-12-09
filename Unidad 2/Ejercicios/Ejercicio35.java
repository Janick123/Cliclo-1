import java.util.Scanner;

public class Ejercicio35 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int operarios;
        int grupos;
        int produccion;
        int sumaProduccion;
        int validos;
        int rechazados;
        int mayor;
        int menor;

        double promedio;
        String clasificacion;
        char opcion;

        do {

            System.out.print("Ingrese la cantidad de operarios: ");
            operarios = entrada.nextInt();

            grupos = operarios / 8;

            sumaProduccion = 0;
            validos = 0;
            rechazados = 0;
            mayor = 0;
            menor = 2000;

            for (int grupo = 1; grupo <= grupos; grupo++) {

                System.out.println("\nGRUPO " + grupo);

                for (int i = 1; i <= 8; i++) {

                    System.out.print("Ingrese la producción (10 - 2000): ");
                    produccion = entrada.nextInt();

                    while (produccion < 10 || produccion > 2000) {
                        System.out.println("Dato inválido. Ingrese nuevamente.");
                        rechazados++;

                        System.out.print("Producción: ");
                        produccion = entrada.nextInt();
                    }

                    validos++;
                    sumaProduccion += produccion;

                    if (produccion > mayor) {
                        mayor = produccion;
                    }

                    if (produccion < menor) {
                        menor = produccion;
                    }

                    if (produccion >= 1500) {

                        if (produccion >= 1800) {
                            clasificacion = "Excelente";
                        } else {
                            clasificacion = "Muy Buena";
                        }

                    } else if (produccion >= 1000) {
                        clasificacion = "Buena";
                    } else if (produccion >= 500) {
                        clasificacion = "Regular";
                    } else {
                        clasificacion = "Baja";
                    }

                    switch (produccion / 500) {

                        case 4:
                        case 3:
                            System.out.println("Categoria A");
                            break;

                        case 2:
                            System.out.println("Categoria B");
                            break;

                        case 1:
                            System.out.println("Categoria C");
                            break;

                        default:
                            System.out.println("Categoria D");
                    }

                    System.out.println("Clasificacion: " + clasificacion);
                }
            }

            promedio = (double) sumaProduccion / validos;

            System.out.println("\n========== INFORME FINAL ==========");
            System.out.println("Total procesado: " + operarios);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio de producción: " + promedio);
            System.out.println("Mayor producción: " + mayor);
            System.out.println("Menor producción: " + menor);

            if (promedio >= 1500) {
                System.out.println("Clasificacion Final: EXCELENTE");
            } else if (promedio >= 1000) {
                System.out.println("Clasificacion Final: BUENA");
            } else if (promedio >= 500) {
                System.out.println("Clasificacion Final: REGULAR");
            } else {
                System.out.println("Clasificacion Final: BAJA");
            }

            System.out.print("\n¿Desea procesar nuevamente? (S/N): ");
            opcion = entrada.next().charAt(0);

        } while (opcion == 'S' || opcion == 's');

        entrada.close();
    }
}