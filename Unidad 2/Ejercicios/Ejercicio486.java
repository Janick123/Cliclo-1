import java.util.Scanner;

public class Ejercicio486 {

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
                int totalConductores = 0;

                double totalGeneral = 0;

                int mayorGeneral = -1;
                int menorGeneral = 501;

                double mejorPromedio = 0;
                int mejorGrupo = 0;

                for (int grupo = 1; grupo <= numGrupos; grupo++) {

                    double sumaGrupo = 0;

                    int mayorGrupo = -1;
                    int menorGrupo = 501;

                    int corto = 0;
                    int medio = 0;
                    int largo = 0;
                    int excelente = 0;

                    System.out.println("\n===== GRUPO " + grupo + " =====");

                    for (int conductor = 1; conductor <= 8; conductor++) {

                        int distancia;

                        while (true) {

                            System.out.print(
                                "Conductor " + conductor +
                                " - Distancia (1 a 500 km): "
                            );

                            distancia = leer.nextInt();

                            if (distancia >= 1 &&
                                distancia <= 500) {
                                break;
                            } else {
                                System.out.println(
                                    "Dato invalido."
                                );
                                rechazados++;
                            }
                        }

                        sumaGrupo += distancia;
                        totalGeneral += distancia;
                        totalConductores++;

                        if (distancia > mayorGrupo) {
                            mayorGrupo = distancia;
                        }

                        if (distancia < menorGrupo) {
                            menorGrupo = distancia;
                        }

                        if (distancia > mayorGeneral) {
                            mayorGeneral = distancia;
                        }

                        if (distancia < menorGeneral) {
                            menorGeneral = distancia;
                        }

                        String clasificacion;

                        if (distancia <= 125) {
                            clasificacion = "Recorrido Corto";
                            corto++;
                        } else if (distancia <= 250) {
                            clasificacion = "Recorrido Medio";
                            medio++;
                        } else if (distancia <= 400) {
                            clasificacion = "Recorrido Largo";
                            largo++;
                        } else {
                            clasificacion =
                                    "Recorrido Excelente";
                            excelente++;
                        }

                        if (grupo == 1) {

                            if (distancia > 450) {

                                clasificacion =
                                    "Conductor Destacado";
                            }
                        }

                        System.out.println(
                            "Clasificacion: "
                            + clasificacion);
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
                        "Total recorrido: "
                        + sumaGrupo + " km");

                    System.out.println(
                        "Promedio: "
                        + promedioGrupo + " km");

                    System.out.println(
                        "Mayor recorrido: "
                        + mayorGrupo + " km");

                    System.out.println(
                        "Menor recorrido: "
                        + menorGrupo + " km");

                    System.out.println(
                        "Recorridos cortos: "
                        + corto);

                    System.out.println(
                        "Recorridos medios: "
                        + medio);

                    System.out.println(
                        "Recorridos largos: "
                        + largo);

                    System.out.println(
                        "Recorridos excelentes: "
                        + excelente);
                }

                double promedioGeneral = 0;

                if (totalConductores > 0) {
                    promedioGeneral =
                        totalGeneral /
                        totalConductores;
                }

                double porcentajeRecorrido = 0;

                if (totalConductores > 0) {
                    porcentajeRecorrido =
                        (totalGeneral * 100) /
                        (500 * totalConductores);
                }

                System.out.println(
                    "\n===== INFORME GENERAL =====");

                System.out.println(
                    "Total General: "
                    + totalGeneral + " km");

                System.out.println(
                    "Promedio General: "
                    + promedioGeneral + " km");

                System.out.println(
                    "Mayor Recorrido: "
                    + mayorGeneral + " km");

                System.out.println(
                    "Menor Recorrido: "
                    + menorGeneral + " km");

                System.out.println(
                    "Registros Rechazados: "
                    + rechazados);

                System.out.printf(
                    "Porcentaje de Recorrido: %.2f%%\n",
                    porcentajeRecorrido);

                System.out.println(
                    "Grupo con mejor promedio: Grupo "
                    + mejorGrupo);
            }

        } while (opcion != 2);

        System.out.println("Programa finalizado.");
        leer.close();
    }
}