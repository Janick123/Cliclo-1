import java.util.Scanner;

public class Ejercicio31 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int estudiantes;
        int grupos;
        int promedioEst;
        int suma;
        int validos;
        int rechazados;
        int mayor;
        int menor;

        double promedioGeneral;
        String clasificacion;
        char opcion;

        do {

            System.out.print("Ingrese la cantidad de estudiantes: ");
            estudiantes = leer.nextInt();

            grupos = estudiantes / 8;

            suma = 0;
            validos = 0;
            rechazados = 0;
            mayor = 0;
            menor = 100;

            for (int grupo = 1; grupo <= grupos; grupo++) {

                System.out.println("\nGRUPO " + grupo);

                for (int i = 1; i <= 8; i++) {

                    System.out.print("Ingrese el promedio (0-100): ");
                    promedioEst = leer.nextInt();

                    while (promedioEst < 0 || promedioEst > 100) {
                        System.out.println("Dato inválido. Ingrese nuevamente.");
                        rechazados++;
                        System.out.print("Promedio: ");
                        promedioEst = leer.nextInt();
                    }

                    validos++;
                    suma += promedioEst;

                    if (promedioEst > mayor) {
                        mayor = promedioEst;
                    }

                    if (promedioEst < menor) {
                        menor = promedioEst;
                    }

                    if (promedioEst >= 90) {

                        if (promedioEst >= 95) {
                            clasificacion = "Sobresaliente";
                        } else {
                            clasificacion = "Excelente";
                        }

                    } else if (promedioEst >= 80) {
                        clasificacion = "Muy Bueno";
                    } else if (promedioEst >= 70) {
                        clasificacion = "Bueno";
                    } else if (promedioEst >= 60) {
                        clasificacion = "Regular";
                    } else {
                        clasificacion = "Deficiente";
                    }

                    switch (promedioEst / 10) {

                        case 10:
                        case 9:
                            System.out.println("Categoria A");
                            break;

                        case 8:
                            System.out.println("Categoria B");
                            break;

                        case 7:
                            System.out.println("Categoria C");
                            break;

                        case 6:
                            System.out.println("Categoria D");
                            break;

                        default:
                            System.out.println("Categoria E");
                    }

                    System.out.println("Clasificacion: " + clasificacion);
                }
            }

            promedioGeneral = (double) suma / validos;

            System.out.println("\n===== INFORME FINAL =====");
            System.out.println("Total procesado: " + estudiantes);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio general: " + promedioGeneral);
            System.out.println("Mayor promedio: " + mayor);
            System.out.println("Menor promedio: " + menor);

            if (promedioGeneral >= 90) {
                System.out.println("Clasificacion Final: EXCELENTE");
            } else if (promedioGeneral >= 80) {
                System.out.println("Clasificacion Final: MUY BUENA");
            } else if (promedioGeneral >= 70) {
                System.out.println("Clasificacion Final: BUENA");
            } else if (promedioGeneral >= 60) {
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