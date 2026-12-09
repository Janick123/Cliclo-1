import java.util.Scanner;

public class Ejercicio30 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int repartidores;
        int grupos;
        int entregas;
        int suma;
        int validos;
        int rechazados;
        int mayor;
        int menor;

        double promedio;
        String clasificacion;
        char opcion;

        do {

            System.out.print("Ingrese la cantidad de repartidores: ");
            repartidores = leer.nextInt();

            grupos = repartidores / 5;

            suma = 0;
            validos = 0;
            rechazados = 0;
            mayor = 0;
            menor = 500;

            for (int grupo = 1; grupo <= grupos; grupo++) {

                System.out.println("\nGrupo " + grupo);

                for (int i = 1; i <= 5; i++) {

                    System.out.print("Ingrese entregas realizadas (0-500): ");
                    entregas = leer.nextInt();

                    while (entregas < 0 || entregas > 500) {
                        System.out.println("Dato inválido. Ingrese nuevamente.");
                        rechazados++;
                        System.out.print("Entregas: ");
                        entregas = leer.nextInt();
                    }

                    validos++;
                    suma += entregas;

                    if (entregas > mayor) {
                        mayor = entregas;
                    }

                    if (entregas < menor) {
                        menor = entregas;
                    }

                    if (entregas >= 400) {

                        if (entregas >= 450) {
                            clasificacion = "Excelente";
                        } else {
                            clasificacion = "Muy Bueno";
                        }

                    } else if (entregas >= 300) {
                        clasificacion = "Bueno";
                    } else if (entregas >= 200) {
                        clasificacion = "Regular";
                    } else {
                        clasificacion = "Deficiente";
                    }

                    switch (entregas / 100) {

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
            System.out.println("Total procesado: " + repartidores);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);

            if (promedio >= 400) {
                System.out.println("Clasificacion Final: EXCELENTE");
            } else if (promedio >= 300) {
                System.out.println("Clasificacion Final: BUENA");
            } else if (promedio >= 200) {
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