import java.util.Scanner;

public class Ejercicio478 {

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

                int numGrupos;

                System.out.print("Ingrese cantidad de grupos: ");
                numGrupos = leer.nextInt();

                double totalGeneral = 0;
                double totalImpuestos = 0;

                int totalFacturas = 0;
                int rechazados = 0;

                double mayorGeneral = -1;
                double menorGeneral = 10001;

                for (int grupo = 1; grupo <= numGrupos; grupo++) {

                    double sumaGrupo = 0;
                    double impuestoGrupo = 0;

                    double mayorGrupo = -1;
                    double menorGrupo = 10001;

                    int pequena = 0;
                    int mediana = 0;
                    int grande = 0;
                    int premium = 0;

                    System.out.println("\n===== GRUPO " + grupo + " =====");

                    for (int factura = 1; factura <= 5; factura++) {

                        double importe;

                        while (true) {

                            System.out.print(
                                "Factura " + factura +
                                " - Ingrese importe ($1 - $10000): "
                            );

                            importe = leer.nextDouble();

                            if (importe >= 1 && importe <= 10000) {
                                break;
                            } else {
                                System.out.println(
                                    "Importe incorrecto."
                                );
                                rechazados++;
                            }
                        }

                        double impuesto = importe * 0.15;
                        double totalFactura = importe + impuesto;

                        sumaGrupo += importe;
                        impuestoGrupo += impuesto;

                        totalGeneral += importe;
                        totalImpuestos += impuesto;

                        totalFacturas++;

                        if (importe > mayorGrupo) {
                            mayorGrupo = importe;
                        }

                        if (importe < menorGrupo) {
                            menorGrupo = importe;
                        }

                        if (importe > mayorGeneral) {
                            mayorGeneral = importe;
                        }

                        if (importe < menorGeneral) {
                            menorGeneral = importe;
                        }

                        String clasificacion;

                        if (importe <= 1000) {
                            clasificacion = "Pequeña";
                            pequena++;
                        } else if (importe <= 3000) {
                            clasificacion = "Mediana";
                            mediana++;
                        } else if (importe <= 7000) {
                            clasificacion = "Grande";
                            grande++;
                        } else {
                            clasificacion = "Premium";
                            premium++;
                        }

                        if (grupo == 1) {
                            if (importe > 8000) {
                                clasificacion =
                                    "Premium Destacada";
                            }
                        }

                        System.out.println(
                                "Impuesto: $" + impuesto);
                        System.out.println(
                                "Total Factura: $" + totalFactura);
                        System.out.println(
                                "Clasificacion: "
                                + clasificacion);
                    }

                    double promedioGrupo = sumaGrupo / 5;

                    System.out.println(
                            "\n--- INFORME DEL GRUPO "
                            + grupo + " ---");

                    System.out.println(
                            "Total Importes: $" + sumaGrupo);

                    System.out.println(
                            "Total Impuestos: $"
                            + impuestoGrupo);

                    System.out.println(
                            "Promedio: $" + promedioGrupo);

                    System.out.println(
                            "Mayor Factura: $" + mayorGrupo);

                    System.out.println(
                            "Menor Factura: $" + menorGrupo);

                    System.out.println(
                            "Facturas Pequeñas: "
                            + pequena);

                    System.out.println(
                            "Facturas Medianas: "
                            + mediana);

                    System.out.println(
                            "Facturas Grandes: "
                            + grande);

                    System.out.println(
                            "Facturas Premium: "
                            + premium);
                }

                double promedioGeneral = 0;

                if (totalFacturas > 0) {
                    promedioGeneral =
                            totalGeneral /
                            totalFacturas;
                }

                double porcentajeFacturado = 0;

                if (totalFacturas > 0) {
                    porcentajeFacturado =
                            (totalGeneral * 100) /
                            (10000 * totalFacturas);
                }

                System.out.println(
                        "\n===== INFORME GENERAL =====");

                System.out.println(
                        "Total Facturado: $"
                        + totalGeneral);

                System.out.println(
                        "Total Impuestos: $"
                        + totalImpuestos);

                System.out.println(
                        "Promedio General: $"
                        + promedioGeneral);

                System.out.println(
                        "Mayor Factura: $"
                        + mayorGeneral);

                System.out.println(
                        "Menor Factura: $"
                        + menorGeneral);

                System.out.println(
                        "Registros Rechazados: "
                        + rechazados);

                System.out.printf(
                        "Porcentaje Facturado: %.2f%%\n",
                        porcentajeFacturado);
            }

        } while (opcion != 2);

        System.out.println("Programa finalizado.");

        leer.close();
    }
}