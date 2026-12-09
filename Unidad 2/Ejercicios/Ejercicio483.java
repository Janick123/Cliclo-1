import java.util.Scanner;

public class Ejercicio483 {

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
                int totalProductos = 0;

                double totalGeneral = 0;

                int mayorGeneral = -1;
                int menorGeneral = 1001;

                double mejorPromedio = 0;
                int mejorGrupo = 0;

                for (int grupo = 1; grupo <= numGrupos; grupo++) {

                    double sumaGrupo = 0;

                    int mayorGrupo = -1;
                    int menorGrupo = 1001;

                    int bajo = 0;
                    int medio = 0;
                    int alto = 0;
                    int excelente = 0;

                    System.out.println("\n===== GRUPO " + grupo + " =====");

                    for (int producto = 1; producto <= 8; producto++) {

                        int stock;

                        while (true) {

                            System.out.print(
                                "Producto " + producto +
                                " - Stock (0 a 1000): "
                            );

                            stock = leer.nextInt();

                            if (stock >= 0 &&
                                stock <= 1000) {
                                break;
                            } else {
                                System.out.println(
                                    "Dato invalido."
                                );
                                rechazados++;
                            }
                        }

                        sumaGrupo += stock;
                        totalGeneral += stock;
                        totalProductos++;

                        if (stock > mayorGrupo) {
                            mayorGrupo = stock;
                        }

                        if (stock < menorGrupo) {
                            menorGrupo = stock;
                        }

                        if (stock > mayorGeneral) {
                            mayorGeneral = stock;
                        }

                        if (stock < menorGeneral) {
                            menorGeneral = stock;
                        }

                        String clasificacion;

                        if (stock <= 200) {
                            clasificacion = "Stock Bajo";
                            bajo++;
                        } else if (stock <= 500) {
                            clasificacion = "Stock Medio";
                            medio++;
                        } else if (stock <= 800) {
                            clasificacion = "Stock Alto";
                            alto++;
                        } else {
                            clasificacion = "Stock Excelente";
                            excelente++;
                        }

                        if (grupo == 1) {

                            if (stock > 900) {

                                clasificacion =
                                    "Producto Estrategico";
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
                        "\n--- INFORME DEL GRUPO "
                        + grupo + " ---");

                    System.out.println(
                        "Total stock: "
                        + sumaGrupo);

                    System.out.println(
                        "Promedio stock: "
                        + promedioGrupo);

                    System.out.println(
                        "Maximo stock: "
                        + mayorGrupo);

                    System.out.println(
                        "Minimo stock: "
                        + menorGrupo);

                    System.out.println(
                        "Stock Bajo: "
                        + bajo);

                    System.out.println(
                        "Stock Medio: "
                        + medio);

                    System.out.println(
                        "Stock Alto: "
                        + alto);

                    System.out.println(
                        "Stock Excelente: "
                        + excelente);
                }

                double promedioGeneral = 0;

                if (totalProductos > 0) {
                    promedioGeneral =
                        totalGeneral /
                        totalProductos;
                }

                double porcentajeStock = 0;

                if (totalProductos > 0) {
                    porcentajeStock =
                        (totalGeneral * 100) /
                        (1000 * totalProductos);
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
                    "Mayor Stock: "
                    + mayorGeneral);

                System.out.println(
                    "Menor Stock: "
                    + menorGeneral);

                System.out.println(
                    "Registros Rechazados: "
                    + rechazados);

                System.out.printf(
                    "Porcentaje de Stock: %.2f%%\n",
                    porcentajeStock);

                System.out.println(
                    "Grupo con mejor promedio: Grupo "
                    + mejorGrupo);
            }

        } while (opcion != 2);

        System.out.println("Programa finalizado.");
        leer.close();
    }
}