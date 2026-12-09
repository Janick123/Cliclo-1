import java.util.Scanner;

public class Ejercicio485 {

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

                System.out.print("Ingrese cantidad de grupos: ");
                int numGrupos = leer.nextInt();

                int rechazados = 0;
                int totalOperarios = 0;

                double totalGeneral = 0;

                int mayorGeneral = -1;
                int menorGeneral = 2001;

                double mejorPromedio = 0;
                int mejorGrupo = 0;

                for (int grupo = 1; grupo <= numGrupos; grupo++) {

                    double sumaGrupo = 0;

                    int mayorGrupo = -1;
                    int menorGrupo = 2001;

                    int baja = 0;
                    int regular = 0;
                    int alta = 0;
                    int excelente = 0;

                    System.out.println("\n===== GRUPO " + grupo + " =====");

                    for (int operario = 1; operario <= 8; operario++) {

                        int produccion;

                        while (true) {

                            System.out.print(
                                "Operario " + operario +
                                " - Produccion (10 a 2000): "
                            );

                            produccion = leer.nextInt();

                            if (produccion >= 10 &&
                                    produccion <= 2000) {
                                break;
                            } else {
                                System.out.println(
                                    "Dato invalido."
                                );
                                rechazados++;
                            }
                        }

                        sumaGrupo += produccion;
                        totalGeneral += produccion;
                        totalOperarios++;

                        if (produccion > mayorGrupo) {
                            mayorGrupo = produccion;
                        }

                        if (produccion < menorGrupo) {
                            menorGrupo = produccion;
                        }

                        if (produccion > mayorGeneral) {
                            mayorGeneral = produccion;
                        }

                        if (produccion < menorGeneral) {
                            menorGeneral = produccion;
                        }

                        String clasificacion;

                        if (produccion <= 500) {
                            clasificacion = "Produccion Baja";
                            baja++;
                        } else if (produccion <= 1000) {
                            clasificacion = "Produccion Regular";
                            regular++;
                        } else if (produccion <= 1500) {
                            clasificacion = "Produccion Alta";
                            alta++;
                        } else {
                            clasificacion = "Produccion Excelente";
                            excelente++;
                        }

                        if (grupo == 1) {

                            if (produccion > 1800) {
                                clasificacion =
                                        "Operario Destacado";
                            }
                        }

                        System.out.println(
                            "Clasificacion: " +
                            clasificacion
                        );
                    }

                    double promedioGrupo = sumaGrupo / 8;

                    if (promedioGrupo > mejorPromedio) {
                        mejorPromedio = promedioGrupo;
                        mejorGrupo = grupo;
                    }

                    System.out.println(
                            "\n--- INFORME DEL GRUPO "
                                    + grupo + " ---");

                    System.out.println(
                            "Total Produccion: "
                                    + sumaGrupo);

                    System.out.println(
                            "Promedio: "
                                    + promedioGrupo);

                    System.out.println(
                            "Mayor Produccion: "
                                    + mayorGrupo);

                    System.out.println(
                            "Menor Produccion: "
                                    + menorGrupo);

                    System.out.println(
                            "Produccion Baja: "
                                    + baja);

                    System.out.println(
                            "Produccion Regular: "
                                    + regular);

                    System.out.println(
                            "Produccion Alta: "
                                    + alta);

                    System.out.println(
                            "Produccion Excelente: "
                                    + excelente);
                }

                double promedioGeneral = 0;

                if (totalOperarios > 0) {
                    promedioGeneral =
                            totalGeneral /
                            totalOperarios;
                }

                double porcentajeProduccion = 0;

                if (totalOperarios > 0) {
                    porcentajeProduccion =
                            (totalGeneral * 100) /
                            (2000 * totalOperarios);
                }

                System.out.println(
                        "\n===== INFORME GENERAL =====");

                System.out.println(
                        "Produccion Total: "
                                + totalGeneral);

                System.out.println(
                        "Promedio General: "
                                + promedioGeneral);

                System.out.println(
                        "Mayor Produccion: "
                                + mayorGeneral);

                System.out.println(
                        "Menor Produccion: "
                                + menorGeneral);

                System.out.println(
                        "Registros Rechazados: "
                                + rechazados);

                System.out.printf(
                        "Porcentaje Produccion: %.2f%%\n",
                        porcentajeProduccion);

                System.out.println(
                        "Grupo con mejor promedio: Grupo "
                                + mejorGrupo);
            }

        } while (opcion != 2);

        System.out.println("Programa finalizado.");
        leer.close();
    }
}