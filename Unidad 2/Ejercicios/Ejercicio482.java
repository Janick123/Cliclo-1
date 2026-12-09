import java.util.Scanner;

public class Ejercicio482 {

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
                int totalVendedores = 0;
                int rechazados = 0;

                double mayorGeneral = -1;
                double menorGeneral = 5001;

                double mejorPromedio = 0;
                int mejorGrupo = 0;

                for (int grupo = 1; grupo <= numGrupos; grupo++) {

                    double sumaGrupo = 0;

                    double mayorGrupo = -1;
                    double menorGrupo = 5001;

                    int bajo = 0;
                    int regular = 0;
                    int bueno = 0;
                    int excelente = 0;

                    System.out.println("\n===== GRUPO " + grupo + " =====");

                    for (int vendedor = 1; vendedor <= 8; vendedor++) {

                        double venta;

                        while (true) {

                            System.out.print(
                                "Vendedor " + vendedor +
                                " - Venta ($100 a $5000): "
                            );

                            venta = leer.nextDouble();

                            if (venta >= 100 &&
                                venta <= 5000) {
                                break;
                            } else {
                                System.out.println(
                                    "Dato invalido."
                                );
                                rechazados++;
                            }
                        }

                        sumaGrupo += venta;
                        totalGeneral += venta;
                        totalVendedores++;

                        if (venta > mayorGrupo) {
                            mayorGrupo = venta;
                        }

                        if (venta < menorGrupo) {
                            menorGrupo = venta;
                        }

                        if (venta > mayorGeneral) {
                            mayorGeneral = venta;
                        }

                        if (venta < menorGeneral) {
                            menorGeneral = venta;
                        }

                        String clasificacion;

                        if (venta <= 1000) {
                            clasificacion =
                                "Bajo rendimiento";
                            bajo++;
                        } else if (venta <= 2500) {
                            clasificacion =
                                "Rendimiento regular";
                            regular++;
                        } else if (venta <= 4000) {
                            clasificacion =
                                "Buen vendedor";
                            bueno++;
                        } else {
                            clasificacion =
                                "Vendedor excelente";
                            excelente++;
                        }

                        if (grupo == 1) {

                            if (venta > 4500) {

                                clasificacion =
                                   "Vendedor Estrella";
                            }
                        }

                        System.out.println(
                            "Clasificacion: "
                            + clasificacion);
                    }

                    double promedioGrupo =
                        sumaGrupo / 8;

                    if (promedioGrupo >
                        mejorPromedio) {

                        mejorPromedio =
                            promedioGrupo;

                        mejorGrupo = grupo;
                    }

                    System.out.println(
                      "\n--- INFORME GRUPO "
                      + grupo + " ---");

                    System.out.println(
                      "Total ventas: $" +
                      sumaGrupo);

                    System.out.println(
                      "Promedio: $" +
                      promedioGrupo);

                    System.out.println(
                      "Mayor venta: $" +
                      mayorGrupo);

                    System.out.println(
                      "Menor venta: $" +
                      menorGrupo);

                    System.out.println(
                      "Bajo rendimiento: "
                      + bajo);

                    System.out.println(
                      "Regular: "
                      + regular);

                    System.out.println(
                      "Buen vendedor: "
                      + bueno);

                    System.out.println(
                      "Excelente: "
                      + excelente);
                }

                double promedioGeneral = 0;

                if (totalVendedores > 0) {

                    promedioGeneral =
                        totalGeneral /
                        totalVendedores;
                }

                double porcentajeVentas = 0;

                if (totalVendedores > 0) {

                    porcentajeVentas =
                        (totalGeneral * 100) /
                        (5000 * totalVendedores);
                }

                System.out.println(
                    "\n===== INFORME GENERAL =====");

                System.out.println(
                    "Total vendido: $" +
                    totalGeneral);

                System.out.println(
                    "Promedio general: $" +
                    promedioGeneral);

                System.out.println(
                    "Mayor venta: $" +
                    mayorGeneral);

                System.out.println(
                    "Menor venta: $" +
                    menorGeneral);

                System.out.println(
                    "Registros rechazados: "
                    + rechazados);

                System.out.printf(
                    "Porcentaje de ventas: %.2f%%\n",
                    porcentajeVentas);

                System.out.println(
                    "Mejor grupo: Grupo "
                    + mejorGrupo);
            }

        } while (opcion != 2);

        System.out.println("Programa finalizado.");
        leer.close();
    }
}