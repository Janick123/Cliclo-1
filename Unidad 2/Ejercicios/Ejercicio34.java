import java.util.Scanner;

public class Ejercicio34 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int clientes;
        int grupos;
        int saldo;
        int sumaSaldos;
        int validos;
        int rechazados;
        int mayor;
        int menor;

        double promedio;
        String clasificacion;
        char opcion;

        do {

            System.out.print("Ingrese la cantidad de clientes: ");
            clientes = entrada.nextInt();

            grupos = clientes / 8;

            sumaSaldos = 0;
            validos = 0;
            rechazados = 0;
            mayor = 0;
            menor = 10000;

            for (int grupo = 1; grupo <= grupos; grupo++) {

                System.out.println("\nGRUPO " + grupo);

                for (int i = 1; i <= 8; i++) {

                    System.out.print("Ingrese saldo (0 - 10000): ");
                    saldo = entrada.nextInt();

                    while (saldo < 0 || saldo > 10000) {
                        System.out.println("Dato inválido. Ingrese nuevamente.");
                        rechazados++;

                        System.out.print("Saldo: ");
                        saldo = entrada.nextInt();
                    }

                    validos++;
                    sumaSaldos += saldo;

                    if (saldo > mayor) {
                        mayor = saldo;
                    }

                    if (saldo < menor) {
                        menor = saldo;
                    }

                    if (saldo >= 8000) {

                        if (saldo >= 9000) {
                            clasificacion = "Cliente Premium";
                        } else {
                            clasificacion = "Cliente Preferencial";
                        }

                    } else if (saldo >= 5000) {
                        clasificacion = "Cliente Oro";
                    } else if (saldo >= 2000) {
                        clasificacion = "Cliente Plata";
                    } else {
                        clasificacion = "Cliente Basico";
                    }

                    switch (saldo / 2000) {

                        case 5:
                        case 4:
                            System.out.println("Categoria A");
                            break;

                        case 3:
                            System.out.println("Categoria B");
                            break;

                        case 2:
                            System.out.println("Categoria C");
                            break;

                        case 1:
                            System.out.println("Categoria D");
                            break;

                        default:
                            System.out.println("Categoria E");
                    }

                    System.out.println("Clasificacion: " + clasificacion);
                }
            }

            promedio = (double) sumaSaldos / validos;

            System.out.println("\n========== INFORME FINAL ==========");
            System.out.println("Total procesado: " + clientes);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio de saldos: " + promedio);
            System.out.println("Mayor saldo: " + mayor);
            System.out.println("Menor saldo: " + menor);

            if (promedio >= 8000) {
                System.out.println("Clasificacion Final: PREMIUM");
            } else if (promedio >= 5000) {
                System.out.println("Clasificacion Final: ORO");
            } else if (promedio >= 2000) {
                System.out.println("Clasificacion Final: PLATA");
            } else {
                System.out.println("Clasificacion Final: BASICO");
            }

            System.out.print("\n¿Desea procesar nuevamente? (S/N): ");
            opcion = entrada.next().charAt(0);

        } while (opcion == 'S' || opcion == 's');

        entrada.close();
    }
}