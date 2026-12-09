import java.util.Scanner;

public class Ejercicio479 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int opcion;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Ejecutar Sistema");
            System.out.println("2. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = leer.nextInt();

            if (opcion == 1) {

                System.out.print("Ingrese cantidad de grupos: ");
                int numGrupos = leer.nextInt();

                double totalGeneral = 0;
                int totalParticipantes = 0;
                int rechazados = 0;

                double mayorGeneral = -1;
                double menorGeneral = 101;

                double mejorPromedio = 0;
                int mejorGrupo = 0;

                for (int grupo = 1; grupo <= numGrupos; grupo++) {

                    double sumaGrupo = 0;

                    double mayorGrupo = -1;
                    double menorGrupo = 101;

                    int deficiente = 0;
                    int regular = 0;
                    int bueno = 0;
                    int excelente = 0;

                    System.out.println("\n===== GRUPO " + grupo + " =====");

                    for (int participante = 1; participante <= 5; participante++) {

                        double puntos;

                        while (true) {

                            System.out.print(
                                "Participante " + participante +
                                " - Ingrese puntos (0-100): "
                            );

                            puntos = leer.nextDouble();

                            if (puntos >= 0 && puntos <= 100) {
                                break;
                            } else {
                                System.out.println("Dato invalido.");
                                rechazados++;
                            }
                        }

                        sumaGrupo += puntos;
                        totalGeneral += puntos;
                        totalParticipantes++;

                        if (puntos > mayorGrupo) {
                            mayorGrupo = puntos;
                        }

                        if (puntos < menorGrupo) {
                            menorGrupo = puntos;
                        }

                        if (puntos > mayorGeneral) {
                            mayorGeneral = puntos;
                        }

                        if (puntos < menorGeneral) {
                            menorGeneral = puntos;
                        }

                        String clasificacion;

                        if (puntos <= 59) {
                            clasificacion = "Deficiente";
                            deficiente++;
                        } else if (puntos <= 69) {
                            clasificacion = "Regular";
                            regular++;
                        } else if (puntos <= 84) {
                            clasificacion = "Bueno";
                            bueno++;
                        } else {
                            clasificacion = "Excelente";
                            excelente++;
                        }

                        if (grupo == 1) {
                            if (puntos > 95) {
                                clasificacion =
                                    "Excelente Sobresaliente";
                            }
                        }

                        System.out.println(
                            "Clasificacion: " + clasificacion
                        );
                    }

                    double promedioGrupo = sumaGrupo / 5;

                    if (promedioGrupo > mejorPromedio) {
                        mejorPromedio = promedioGrupo;
                        mejorGrupo = grupo;
                    }

                    System.out.println(
                        "\n--- INFORME DEL GRUPO " + grupo + " ---");

                    System.out.println(
                        "Total puntos: " + sumaGrupo);

                    System.out.println(
                        "Promedio: " + promedioGrupo);

                    System.out.println(
                        "Mayor puntaje: " + mayorGrupo);

                    System.out.println(
                        "Menor puntaje: " + menorGrupo);

                    System.out.println(
                        "Deficientes: " + deficiente);

                    System.out.println(
                        "Regulares: " + regular);

                    System.out.println(
                        "Buenos: " + bueno);

                    System.out.println(
                        "Excelentes: " + excelente);
                }

                double promedioGeneral = 0;

                if (totalParticipantes > 0) {
                    promedioGeneral =
                        totalGeneral / totalParticipantes;
                }

                double porcentajeGeneral = 0;

                if (totalParticipantes > 0) {
                    porcentajeGeneral =
                        (totalGeneral * 100) /
                        (100 * totalParticipantes);
                }

                System.out.println(
                    "\n===== INFORME GENERAL =====");

                System.out.println(
                    "Total General: " + totalGeneral);

                System.out.println(
                    "Promedio General: " + promedioGeneral);

                System.out.println(
                    "Mayor Puntaje: " + mayorGeneral);

                System.out.println(
                    "Menor Puntaje: " + menorGeneral);

                System.out.println(
                    "Registros rechazados: " + rechazados);

                System.out.printf(
                    "Porcentaje General: %.2f%%\n",
                    porcentajeGeneral);

                System.out.println(
                    "Grupo con mejor promedio: Grupo "
                    + mejorGrupo);
            }

        } while (opcion != 2);

        System.out.println("Programa finalizado.");
        leer.close();
    }
}