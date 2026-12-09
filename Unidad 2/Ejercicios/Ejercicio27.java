import java.util.Scanner;

public class Ejercicio27 {

    static final int REGISTROS_POR_TRABAJADOR = 5;
    static final double MIN_HORAS = 0;
    static final double MAX_HORAS = 240;
    static String clasificar(double horas) {
        String clasificacion;
        if (horas == 0) {                         
            clasificacion = "Ausente";
        } else {
            if (horas < 80) {                     
                clasificacion = "Asistencia baja";
            } else if (horas < 160) {
                clasificacion = "Asistencia media";
            } else {
                if (horas <= 200) {               
                    clasificacion = "Asistencia completa";
                } else {
                    if (horas > 220) {            
                        clasificacion = "Sobrecarga laboral";
                    } else {
                        clasificacion = "Horas extra";
                    }
                }
            }
        }
        return clasificacion;
    }

    static String clasificacionFinal(double promedio) {
        if (promedio < 80) {
            return "Deficiente";
        } else if (promedio < 160) {
            return "Regular";
        } else if (promedio <= 200) {
            return "Buena";
        } else {
            return "Excelente";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char repetir;

        do {
            int n = 0;
            while (n <= 0) {
                System.out.print("Cantidad de trabajadores a procesar: ");
                n = sc.nextInt();
                if (n <= 0) {
                    System.out.println("  Error: debe ser mayor que 0.");
                }
            }

            int validos = 0, rechazados = 0;
            double sumaGeneral = 0;
            double mayor = MIN_HORAS - 1;   
            double menor = MAX_HORAS + 1;
            int cumplen = 0, ausentes = 0;

            for (int t = 1; t <= n; t++) {
                System.out.println("\n=== Trabajador " + t + " ===");
                double sumaTrab = 0;
                double mayorTrab = MIN_HORAS - 1;
                double menorTrab = MAX_HORAS + 1;

                for (int r = 1; r <= REGISTROS_POR_TRABAJADOR; r++) {
                    double horas;

                    System.out.print("Registro " + r + " - horas trabajadas (0-240): ");
                    horas = sc.nextDouble();
                    while (horas < MIN_HORAS || horas > MAX_HORAS) {
                        rechazados++;
                        System.out.println("  Dato invalido. Debe estar entre 0 y 240.");
                        System.out.print("Registro " + r + " - horas trabajadas (0-240): ");
                        horas = sc.nextDouble();
                    }

                    validos++;
                    sumaTrab += horas;
                    sumaGeneral += horas;
                    if (horas > mayorTrab) mayorTrab = horas;
                    if (horas < menorTrab) menorTrab = horas;
                    if (horas > mayor) mayor = horas;
                    if (horas < menor) menor = horas;

                    String jornada;
                    if (horas >= 160) {
                        jornada = "Cumple jornada";
                        cumplen++;
                    } else {
                        jornada = "No cumple jornada";
                    }
                    if (horas == 0) ausentes++;

                    System.out.println("  -> " + clasificar(horas) + " | " + jornada);
                }

                double promTrab = sumaTrab / REGISTROS_POR_TRABAJADOR;
                System.out.println("--- Parcial trabajador " + t + " ---");
                System.out.println("Total horas: " + sumaTrab);
                System.out.println("Promedio:    " + promTrab);
                System.out.println("Mayor: " + mayorTrab + " | Menor: " + menorTrab);
                System.out.println("Clasificacion: " + clasificacionFinal(promTrab));
            }

            double promedio = sumaGeneral / validos;
            System.out.println("\n========== INFORME FINAL ==========");
            System.out.println("Total procesado (intentos): " + (validos + rechazados));
            System.out.println("Registros validos:          " + validos);
            System.out.println("Registros rechazados:       " + rechazados);
            System.out.println("Total de horas:             " + sumaGeneral);
            System.out.printf("Promedio:                   %.2f%n", promedio);
            System.out.println("Mayor valor:                " + mayor);
            System.out.println("Menor valor:                " + menor);
            System.out.println("Registros que cumplen jornada: " + cumplen);
            System.out.println("Registros de ausencia:         " + ausentes);
            System.out.println("Clasificacion final:        " + clasificacionFinal(promedio));
            System.out.println("===================================");
            System.out.print("\nDesea procesar otro lote? (S/N): ");
            repetir = sc.next().toUpperCase().charAt(0);
        } while (repetir == 'S');

        System.out.println("Programa finalizado.");
        sc.close();
    }    
}    