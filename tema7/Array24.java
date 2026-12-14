
import java.util.Scanner;

public class Array24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] nombres = new String[20];
        double[] notas = new double[20];

        for (int i = 0; i < 20; i++) {
            System.out.print("Nombre del alumno: ");
            nombres[i] = sc.nextLine();

            System.out.print("Nota del alumno: ");
            notas[i] = sc.nextDouble();
            sc.nextLine();
        }

        int opcion;

        do {
            System.out.println("\n--- GESTION DE NOTAS ---");
            System.out.println("1. Buscar alumno");
            System.out.println("2. Modificar nota");
            System.out.println("3. Media de la clase");
            System.out.println("4. Media de suspensos");
            System.out.println("5. Mejor nota");
            System.out.println("6. Peor nota");
            System.out.println("7. Salir");
            System.out.print("Elige una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Nombre del alumno: ");
                    String buscar = sc.nextLine();

                    int posicion = -1;

                    for (int i = 0; i < 20; i++) {
                        if (nombres[i].equalsIgnoreCase(buscar)) {
                            posicion = i;
                        }
                    }

                    if (posicion != -1) {
                        System.out.println("Nombre: " + nombres[posicion]);
                        System.out.println("Nota: " + notas[posicion]);
                    } else {
                        System.out.println("Alumno no encontrado.");
                    }
                    break;

                case 2:
                    System.out.print("Alumno a modificar: ");
                    String modificar = sc.nextLine();

                    int pos = -1;

                    for (int i = 0; i < 20; i++) {
                        if (nombres[i].equalsIgnoreCase(modificar)) {
                            pos = i;
                        }
                    }

                    if (pos != -1) {
                        System.out.print("Nueva nota: ");
                        notas[pos] = sc.nextDouble();
                        sc.nextLine();

                        System.out.println("Nota modificada.");
                    } else {
                        System.out.println("Alumno no encontrado.");
                    }
                    break;

                case 3:
                    double suma = 0;

                    for (int i = 0; i < 20; i++) {
                        suma = suma + notas[i];
                    }

                    System.out.println("Media de la clase: " + (suma / 20));
                    break;

                case 4:
                    double sumaSuspensos = 0;
                    int contador = 0;

                    for (int i = 0; i < 20; i++) {
                        if (notas[i] < 5) {
                            sumaSuspensos = sumaSuspensos + notas[i];
                            contador++;
                        }
                    }

                    if (contador > 0) {
                        System.out.println("Media de suspensos: "
                                + (sumaSuspensos / contador));
                    } else {
                        System.out.println("No hay suspensos.");
                    }
                    break;

                case 5:
                    int mejor = 0;

                    for (int i = 1; i < 20; i++) {
                        if (notas[i] > notas[mejor]) {
                            mejor = i;
                        }
                    }

                    System.out.println("Mejor alumno: " + nombres[mejor]);
                    System.out.println("Nota: " + notas[mejor]);
                    break;

                case 6:
                    int peor = 0;

                    for (int i = 1; i < 20; i++) {
                        if (notas[i] < notas[peor]) {
                            peor = i;
                        }
                    }

                    System.out.println("Peor alumno: " + nombres[peor]);
                    System.out.println("Nota: " + notas[peor]);
                    break;

                case 7:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 7);

        sc.close();
    }
}
