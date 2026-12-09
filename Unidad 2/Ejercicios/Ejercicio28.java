import java.util.Scanner;

public class Ejercicio28 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int cantidadFacturas;
        int procesados = 0;
        int validos = 0;
        int rechazados = 0;

        double importe;
        double totalImportes = 0;
        double promedio;
        double mayor = 0;
        double menor = 10001;

        System.out.print("Ingrese la cantidad de facturas: ");
        cantidadFacturas = sc.nextInt();

        while (cantidadFacturas <= 0) {
            System.out.println("Error: la cantidad debe ser mayor a 0.");
            System.out.print("Ingrese nuevamente la cantidad: ");
            cantidadFacturas = sc.nextInt();
        }

        int grupos = (cantidadFacturas + 4) / 5;
        for (int grupo = 1; grupo <= grupos; grupo++) {

            double sumaGrupo = 0;
            int validosGrupo = 0;

            System.out.println("\n========== GRUPO " + grupo + " ==========");

            // Procesar hasta 5 facturas por grupo
            for (int registro = 1;
                 registro <= 5 && procesados < cantidadFacturas;
                 registro++) {

                do {
                    System.out.print("Ingrese importe de la factura "
                            + (procesados + 1) + " (1 a 10000): ");

                    importe = sc.nextDouble();

                    if (importe < 1 || importe > 10000) {
                        System.out.println("Importe invalido. "
                                + "Debe estar entre 1 y 10000.");
                        rechazados++;
                    }

                } while (importe < 1 || importe > 10000);

                validos++;
                validosGrupo++;
                procesados++;
                totalImportes += importe;
                sumaGrupo += importe;

                if (importe > mayor) {
                    mayor = importe;
                }

                if (importe < menor) {
                    menor = importe;
                }

                if (importe <= 100) {
                    System.out.println("Clasificacion: BAJA");

                } else if (importe <= 500) {
                    System.out.println("Clasificacion: MEDIA");

                } else if (importe <= 2000) {
                    System.out.println("Clasificacion: ALTA");

                } else {
                    System.out.println("Clasificacion: MUY ALTA");
                }

                if (importe >= 501) {
                    if (importe <= 10000) {
                        System.out.println("Observacion: "
                                + "factura de importe elevado.");
                    }
                }

            } 

            if (validosGrupo > 0) {

                double promedioGrupo = sumaGrupo / validosGrupo;

                System.out.println("\n--- RESULTADOS DEL GRUPO " + grupo + " ---");
                System.out.println("Facturas del grupo: " + validosGrupo);
                System.out.printf("Total del grupo: $%.2f%n", sumaGrupo);
                System.out.printf("Promedio del grupo: $%.2f%n", promedioGrupo);
            }

        } 

        promedio = totalImportes / validos;

        System.out.println("\n==================================");
        System.out.println("       INFORME DE FACTURACION");
        System.out.println("==================================");

        System.out.println("Total procesado: " + procesados);
        System.out.println("Facturas validas: " + validos);
        System.out.println("Importes rechazados: " + rechazados);
        System.out.printf("Total facturado: $%.2f%n", totalImportes);
        System.out.printf("Promedio: $%.2f%n", promedio);
        System.out.printf("Mayor valor: $%.2f%n", mayor);
        System.out.printf("Menor valor: $%.2f%n", menor);

        if (promedio <= 100) {
            System.out.println("Clasificacion final: BAJA");

        } else if (promedio <= 500) {
            System.out.println("Clasificacion final: MEDIA");

        } else if (promedio <= 2000) {
            System.out.println("Clasificacion final: ALTA");

        } else {
            System.out.println("Clasificacion final: MUY ALTA");
        }

        sc.close();
    }
}