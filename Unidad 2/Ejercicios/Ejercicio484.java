import java.util.Scanner;

public class Ejercicio484 {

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
                int totalClientes = 0;
                int rechazados = 0;

                double mayorGeneral = -1;
                double menorGeneral = 10001;

                double mejorPromedio = 0;
                int mejorGrupo = 0;

                for (int grupo = 1; grupo <= numGrupos; grupo++) {

                    double sumaGrupo = 0;

                    double mayorGrupo = -1;
                    double menorGrupo = 10001;

                    int bajo = 0;
                    int medio = 0;
                    int alto = 0;
                    int preferencial = 0;

                    System.out.println("\n===== GRUPO " + grupo + " =====");

                    for (int cliente = 1; cliente <= 8; cliente++) {

                        double saldo;

                        while (true) {

                            System.out.print(
                                "Cliente " + cliente +
                                " - Ingrese saldo ($0 a $10000): "
                            );

                            saldo = leer.nextDouble();

                            if (saldo >= 0 && saldo <= 10000) {
                                break;
                            } else {
                                System.out.println("Dato invalido.");
                                rechazados++;
                            }
                        }

                        sumaGrupo += saldo;
                        totalGeneral += saldo;
                        totalClientes++;

                        if (saldo > mayorGrupo) {
                            mayorGrupo = saldo;
                        }

                        if (saldo < menorGrupo) {
                            menorGrupo = saldo;
                        }

                        if (saldo > mayorGeneral) {
                            mayorGeneral = saldo;
                        }

                        if (saldo < menorGeneral) {
                            menorGeneral = saldo;
                        }

                        String clasificacion;

                        if (saldo <= 2500) {
                            clasificacion = "Saldo Bajo";
                            bajo++;
                        } else if (saldo <= 5000) {
                            clasificacion = "Saldo Medio";
                            medio++;
                        } else if (saldo <= 7500) {
                            clasificacion = "Saldo Alto";
                            alto++;
                        } else {
                            clasificacion = "Cliente Preferencial";
                            preferencial++;
                        }

                        if (grupo == 1) {

                            if (saldo > 9000) {
                                clasificacion = "Cliente VIP";
                            }
                        }

                        System.out.println(
                            "Clasificacion: " + clasificacion
                        );
                    }

                    double promedioGrupo = sumaGrupo / 8;

                    if (promedioGrupo > mejorPromedio) {
                        mejorPromedio = promedioGrupo;
                        mejorGrupo = grupo;
                    }

                    System.out.println(
                        "\n--- INFORME DEL GRUPO "
                        + grupo + " ---"
                    );

                    System.out.println(
                        "Total saldos: $" + sumaGrupo
                    );

                    System.out.println(
                        "Promedio: $" + promedioGrupo
                    );

                    System.out.println(
                        "Saldo maximo: $" + mayorGrupo
                    );

                    System.out.println(
                        "Saldo minimo: $" + menorGrupo
                    );

                    System.out.println(
                        "Saldo Bajo: " + bajo
                    );

                    System.out.println(
                        "Saldo Medio: " + medio
                    );

                    System.out.println(
                        "Saldo Alto: " + alto
                    );

                    System.out.println(
                        "Cliente Preferencial: "
                        + preferencial
                    );
                }

                double promedioGeneral = 0;

                if (totalClientes > 0) {
                    promedioGeneral =
                        totalGeneral / totalClientes;
                }

                double porcentajeSaldo = 0;

                if (totalClientes > 0) {
                    porcentajeSaldo =
                        (totalGeneral * 100) /
                        (10000 * totalClientes);
                }

                System.out.println(
                    "\n===== INFORME GENERAL ====="
                );

                System.out.println(
                    "Total General: $" + totalGeneral
                );

                System.out.println(
                    "Promedio General: $" + promedioGeneral
                );

                System.out.println(
                    "Saldo Maximo: $" + mayorGeneral
                );

                System.out.println(
                    "Saldo Minimo: $" + menorGeneral
                );

                System.out.println(
                    "Registros Rechazados: " + rechazados
                );

                System.out.printf(
                    "Porcentaje de Saldos: %.2f%%\n",
                    porcentajeSaldo
                );

                System.out.println(
                    "Grupo con mejor promedio: Grupo "
                    + mejorGrupo
                );
            }

        } while (opcion != 2);

        System.out.println("Programa finalizado.");
        leer.close();
    }
}