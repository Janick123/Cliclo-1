import java.util.Scanner;

public class Ejercicio36 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int conductores;
        int grupos;
        int distancia;
        int sumaDistancias;
        int validos;
        int rechazados;
        int mayor;
        int menor;

        double promedio;
        String clasificacion;
        char opcion;

        do {

            System.out.print("Ingrese la cantidad de conductores: ");
            conductores = entrada.nextInt();

            grupos = conductores / 8;

            sumaDistancias = 0;
            validos = 0;
            rechazados = 0;
            mayor = 0;
            menor = 500;

            for (int grupo = 1; grupo <= grupos; grupo++) {

                System.out.println("\nGRUPO " + grupo);

                for (int i = 1; i <= 8; i++) {

                    System.out.print("Ingrese distancia recorrida (1 - 500 km): ");
                    distancia = entrada.nextInt();

                    while (distancia < 1 || distancia > 500) {
                        System.out.println("Dato inválido. Ingrese nuevamente.");
                        rechazados++;

                        System.out.print("Distancia: ");
                        distancia = entrada.nextInt();
                    }

                    validos++;
                    sumaDistancias += distancia;

                    if (distancia > mayor) {
                        mayor = distancia;
                    }

                    if (distancia < menor) {
                        menor = distancia;
                    }

                    if (distancia >= 400) {

                        if (distancia >= 450) {
                            clasificacion = "Excelente";
                        } else {
                            clasificacion = "Muy Buena";
                        }

                    } else if (distancia >= 300) {
                        clasificacion = "Buena";
                    } else if (distancia >= 150) {
                        clasificacion = "Regular";
                    } else {
                        clasificacion = "Baja";
                    }

                    switch (distancia / 100) {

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

            promedio = (double) sumaDistancias / validos;

            System.out.println("\n========== INFORME FINAL ==========");
            System.out.println("Total procesado: " + conductores);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio de distancia: " + promedio);
            System.out.println("Mayor distancia: " + mayor);
            System.out.println("Menor distancia: " + menor);

            if (promedio >= 400) {
                System.out.println("Clasificacion Final: EXCELENTE");
            } else if (promedio >= 300) {
                System.out.println("Clasificacion Final: BUENA");
            } else if (promedio >= 150) {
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