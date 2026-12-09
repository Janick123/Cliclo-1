import java.util.Scanner;

public class Ejercicio29 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int participantes;
        int grupos;
        int nivel;
        int suma;
        int validos;
        int rechazados;
        int mayor;
        int menor;

        double promedio;
        String clasificacion;
        char opcion;

        do {

            System.out.print("Ingrese la cantidad de participantes: ");
            participantes = leer.nextInt();

            grupos = participantes / 5;

            suma = 0;
            validos = 0;
            rechazados = 0;
            mayor = 0;
            menor = 100;

            for (int grupo = 1; grupo <= grupos; grupo++) {

                System.out.println("\nGRUPO " + grupo);

                for (int i = 1; i <= 5; i++) {

                    System.out.print("Ingrese nivel alcanzado (0-100): ");
                    nivel = leer.nextInt();

                    while (nivel < 0 || nivel > 100) {
                        System.out.println("Dato inválido. Ingrese nuevamente.");
                        rechazados++;
                        System.out.print("Nivel: ");
                        nivel = leer.nextInt();
                    }

                    validos++;
                    suma += nivel;

                    if (nivel > mayor) {
                        mayor = nivel;
                    }

                    if (nivel < menor) {
                        menor = nivel;
                    }

                    if (nivel >= 90) {

                        if (nivel >= 95) {
                            clasificacion = "Excelente Superior";
                        } else {
                            clasificacion = "Excelente";
                        }

                    } else if (nivel >= 80) {
                        clasificacion = "Muy Bueno";
                    } else if (nivel >= 70) {
                        clasificacion = "Bueno";
                    } else if (nivel >= 60) {
                        clasificacion = "Regular";
                    } else {
                        clasificacion = "Deficiente";
                    }

                    switch (nivel / 10) {
                        case 10:
                        case 9:
                            System.out.println("Categoria A");
                            break;

                        case 8:
                            System.out.println("Categoria B");
                            break;

                        case 7:
                            System.out.println("Categoria C");
                            break;

                        case 6:
                            System.out.println("Categoria D");
                            break;

                        default:
                            System.out.println("Categoria E");
                    }

                    System.out.println("Clasificacion: " + clasificacion);
                }
            }

            promedio = (double) suma / validos;

            System.out.println("\n===== INFORME FINAL =====");
            System.out.println("Total procesado: " + participantes);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);

            if (promedio >= 90) {
                System.out.println("Clasificacion Final: EXCELENTE");
            } else if (promedio >= 80) {
                System.out.println("Clasificacion Final: MUY BUENA");
            } else if (promedio >= 70) {
                System.out.println("Clasificacion Final: BUENA");
            } else if (promedio >= 60) {
                System.out.println("Clasificacion Final: REGULAR");
            } else {
                System.out.println("Clasificacion Final: DEFICIENTE");
            }

            System.out.print("\n¿Desea procesar nuevamente? (S/N): ");
            opcion = leer.next().charAt(0);

        } while (opcion == 'S' || opcion == 's');

        leer.close();
    }
}

