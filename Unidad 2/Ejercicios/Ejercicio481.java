import java.util.Scanner;

public class Ejercicio481 {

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

                double totalGeneral = 0;
                int totalEstudiantes = 0;
                int rechazados = 0;

                double mayorGeneral = -1;
                double menorGeneral = 101;

                double mejorPromedioGrupo = 0;
                int mejorGrupo = 0;

                for (int grupo = 1; grupo <= numGrupos; grupo++) {

                    double sumaGrupo = 0;

                    double mayorGrupo = -1;
                    double menorGrupo = 101;

                    int reprobado = 0;
                    int regular = 0;
                    int bueno = 0;
                    int excelente = 0;

                    System.out.println("\n===== GRUPO " + grupo + " =====");

                    for (int estudiante = 1; estudiante <= 8; estudiante++) {

                        double promedio;

                        while (true) {

                            System.out.print(
                                "Estudiante " + estudiante +
                                " - Ingrese promedio (0-100): "
                            );

                            promedio = leer.nextDouble();

                            if (promedio >= 0 && promedio <= 100) {
                                break;
                            } else {
                                System.out.println("Dato invalido.");
                                rechazados++;
                            }
                        }

                        sumaGrupo += promedio;
                        totalGeneral += promedio;
                        totalEstudiantes++;

                        if (promedio > mayorGrupo) {
                            mayorGrupo = promedio;
                        }

                        if (promedio < menorGrupo) {
                            menorGrupo = promedio;
                        }

                        if (promedio > mayorGeneral) {
                            mayorGeneral = promedio;
                        }

                        if (promedio < menorGeneral) {
                            menorGeneral = promedio;
                        }

                        String clasificacion;

                        if (promedio < 60) {
                            clasificacion = "Reprobado";
                            reprobado++;
                        } else if (promedio < 70) {
                            clasificacion = "Regular";
                            regular++;
                        } else if (promedio < 85) {
                            clasificacion = "Bueno";
                            bueno++;
                        } else {
                            clasificacion = "Excelente";
                            excelente++;
                        }

                        if (grupo == 1) {

                            if (promedio > 95) {
                                clasificacion =
                                        "Excelente con Honores";
                            }
                        }

                        System.out.println(
                                "Clasificacion: " +
                                clasificacion);
                    }

                    double promedioGrupo = sumaGrupo / 8;

                    if (promedioGrupo >
                            mejorPromedioGrupo) {

                        mejorPromedioGrupo = promedioGrupo;
                        mejorGrupo = grupo;
                    }

                    System.out.println(
                            "\n--- INFORME DEL GRUPO "
                            + grupo + " ---");

                    System.out.println(
                            "Total acumulado: "
                            + sumaGrupo);

                    System.out.println(
                            "Promedio grupal: "
                            + promedioGrupo);

                    System.out.println(
                            "Maximo: "
                            + mayorGrupo);

                    System.out.println(
                            "Minimo: "
                            + menorGrupo);

                    System.out.println(
                            "Reprobados: "
                            + reprobado);

                    System.out.println(
                            "Regulares: "
                            + regular);

                    System.out.println(
                            "Buenos: "
                            + bueno);

                    System.out.println(
                            "Excelentes: "
                            + excelente);
                }

                double promedioGeneral = 0;

                if (totalEstudiantes > 0) {
                    promedioGeneral =
                            totalGeneral /
                            totalEstudiantes;
                }

                double porcentajeRendimiento = 0;

                if (totalEstudiantes > 0) {
                    porcentajeRendimiento =
                            (totalGeneral * 100) /
                            (100 * totalEstudiantes);
                }

                System.out.println(
                        "\n===== INFORME GENERAL =====");

                System.out.println(
                        "Total General: "
                        + totalGeneral);

                System.out.println(
                        "Promedio General: "
                        + promedioGeneral);

                System.out.println(
                        "Mayor Nota: "
                        + mayorGeneral);

                System.out.println(
                        "Menor Nota: "
                        + menorGeneral);

                System.out.println(
                        "Registros Rechazados: "
                        + rechazados);

                System.out.printf(
                        "Porcentaje de Rendimiento: %.2f%%\n",
                        porcentajeRendimiento);

                System.out.println(
                        "Grupo con mejor promedio: Grupo "
                        + mejorGrupo);
            }

        } while (opcion != 2);

        System.out.println("Programa finalizado.");
        leer.close();
    }
}