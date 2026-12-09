import java.util.Scanner;

public class Ejercicio477 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int opcion;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Ejecutar sistema");
            System.out.println("2. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = leer.nextInt();

            if (opcion == 1) {

                int numGrupos;

                System.out.print("Ingrese cantidad de grupos: ");
                numGrupos = leer.nextInt();

                double totalGeneral = 0;
                int totalRegistros = 0;
                int rechazados = 0;

                double mayorGeneral = -1;
                double menorGeneral = 241;

                for (int grupo = 1; grupo <= numGrupos; grupo++) {

                    double sumaGrupo = 0;
                    double mayorGrupo = -1;
                    double menorGrupo = 241;

                    int baja = 0;
                    int regular = 0;
                    int buena = 0;
                    int excelente = 0;

                    System.out.println("\n===== GRUPO " + grupo + " =====");

                    for (int registro = 1; registro <= 5; registro++) {

                        double horas;

                        while (true) {
                            System.out.print(
                                "Registro " + registro +
                                " - Horas trabajadas (0-240): "
                            );

                            horas = leer.nextDouble();

                            if (horas >= 0 && horas <= 240) {
                                break;
                            } else {
                                System.out.println("Dato invalido.");
                                rechazados++;
                            }
                        }

                        sumaGrupo += horas;
                        totalGeneral += horas;
                        totalRegistros++;

                        if (horas > mayorGrupo) {
                            mayorGrupo = horas;
                        }

                        if (horas < menorGrupo) {
                            menorGrupo = horas;
                        }

                        if (horas > mayorGeneral) {
                            mayorGeneral = horas;
                        }

                        if (horas < menorGeneral) {
                            menorGeneral = horas;
                        }

                        String clasificacion;

                        if (horas <= 80) {
                            clasificacion = "Baja";
                            baja++;
                        } else if (horas <= 160) {
                            clasificacion = "Regular";
                            regular++;
                        } else if (horas <= 200) {
                            clasificacion = "Buena";
                            buena++;
                        } else {
                            clasificacion = "Excelente";
                            excelente++;
                        }

                        if (grupo == 1) {
                            if (horas > 220) {
                                clasificacion += " - Destacado";
                            }
                        }

                        System.out.println(
                            "Clasificacion: " + clasificacion
                        );
                    }

                    double promedioGrupo = sumaGrupo / 5;

                    System.out.println("\n--- INFORME DEL GRUPO " + grupo + " ---");
                    System.out.println("Total horas: " + sumaGrupo);
                    System.out.println("Promedio: " + promedioGrupo);
                    System.out.println("Mayor: " + mayorGrupo);
                    System.out.println("Menor: " + menorGrupo);
                    System.out.println("Baja: " + baja);
                    System.out.println("Regular: " + regular);
                    System.out.println("Buena: " + buena);
                    System.out.println("Excelente: " + excelente);
                }

                double promedioGeneral = 0;

                if (totalRegistros > 0) {
                    promedioGeneral = totalGeneral / totalRegistros;
                }

                double porcentajeExcelente = 0;

                if (totalRegistros > 0) {
                    porcentajeExcelente =
                            (double) 100 * totalGeneral
                            / (240 * totalRegistros);
                }

                System.out.println("\n===== INFORME GENERAL =====");
                System.out.println("Total general: " + totalGeneral);
                System.out.println("Promedio general: " + promedioGeneral);
                System.out.println("Mayor registro: " + mayorGeneral);
                System.out.println("Menor registro: " + menorGeneral);
                System.out.println("Registros rechazados: " + rechazados);
                System.out.printf("Porcentaje global: %.2f%%\n",
                        porcentajeExcelente);

            }

        } while (opcion != 2);

        System.out.println("Programa finalizado.");

        leer.close();
    }
}