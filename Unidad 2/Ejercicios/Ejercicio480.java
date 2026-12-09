import java.util.Scanner;

public class Ejercicio480 {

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
                int totalRepartidores = 0;

                double totalGeneral = 0;

                int mayorGeneral = -1;
                int menorGeneral = 501;

                double mejorPromedio = 0;
                int mejorGrupo = 0;

                for (int grupo = 1; grupo <= numGrupos; grupo++) {

                    double sumaGrupo = 0;

                    int mayorGrupo = -1;
                    int menorGrupo = 501;

                    int bajo = 0;
                    int regular = 0;
                    int bueno = 0;
                    int excelente = 0;

                    System.out.println("\n===== GRUPO " + grupo + " =====");

                    for (int repartidor = 1; repartidor <= 5; repartidor++) {

                        int entregas;

                        while (true) {

                            System.out.print(
                                "Repartidor " + repartidor +
                                " - Entregas (0 a 500): "
                            );

                            entregas = leer.nextInt();

                            if (entregas >= 0 && entregas <= 500) {
                                break;
                            } else {
                                System.out.println(
                                    "Dato invalido."
                                );
                                rechazados++;
                            }
                        }

                        sumaGrupo += entregas;
                        totalGeneral += entregas;
                        totalRepartidores++;

                        if (entregas > mayorGrupo) {
                            mayorGrupo = entregas;
                        }

                        if (entregas < menorGrupo) {
                            menorGrupo = entregas;
                        }

                        if (entregas > mayorGeneral) {
                            mayorGeneral = entregas;
                        }

                        if (entregas < menorGeneral) {
                            menorGeneral = entregas;
                        }

                        String clasificacion;

                        if (entregas <= 100) {
                            clasificacion = "Bajo Rendimiento";
                            bajo++;
                        } else if (entregas <= 250) {
                            clasificacion = "Regular";
                            regular++;
                        } else if (entregas <= 400) {
                            clasificacion = "Buen Rendimiento";
                            bueno++;
                        } else {
                            clasificacion = "Excelente Rendimiento";
                            excelente++;
                        }

                        if (grupo == 1) {

                            if (entregas > 450) {
                                clasificacion =
                                    "Repartidor Estrella";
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
                        "\n--- INFORME DEL GRUPO "
                        + grupo + " ---");

                    System.out.println(
                        "Total entregas: " + sumaGrupo);

                    System.out.println(
                        "Promedio: " + promedioGrupo);

                    System.out.println(
                        "Mayor entrega: " + mayorGrupo);

                    System.out.println(
                        "Menor entrega: " + menorGrupo);

                    System.out.println(
                        "Bajo rendimiento: " + bajo);

                    System.out.println(
                        "Regular: " + regular);

                    System.out.println(
                        "Bueno: " + bueno);

                    System.out.println(
                        "Excelente: " + excelente);
                }

                double promedioGeneral = 0;

                if (totalRepartidores > 0) {
                    promedioGeneral =
                        totalGeneral / totalRepartidores;
                }

                double porcentajeCumplimiento = 0;

                if (totalRepartidores > 0) {
                    porcentajeCumplimiento =
                        (totalGeneral * 100) /
                        (500 * totalRepartidores);
                }

                System.out.println(
                    "\n===== INFORME GENERAL =====");

                System.out.println(
                    "Total General: " + totalGeneral);

                System.out.println(
                    "Promedio General: "
                    + promedioGeneral);

                System.out.println(
                    "Mayor Registro: "
                    + mayorGeneral);

                System.out.println(
                    "Menor Registro: "
                    + menorGeneral);

                System.out.println(
                    "Registros Rechazados: "
                    + rechazados);

                System.out.printf(
                    "Porcentaje de Cumplimiento: %.2f%%\n",
                    porcentajeCumplimiento);

                System.out.println(
                    "Grupo con mejor promedio: Grupo "
                    + mejorGrupo);
            }

        } while (opcion != 2);

        System.out.println("Programa finalizado.");
        leer.close();
    }
}