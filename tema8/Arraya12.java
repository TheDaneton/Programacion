import java.util.Scanner;

public class Arraya12 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] asientos = new int[8][10];

        int opcion;
        int fila;
        int columna;

        do {

            System.out.println("\n--- CINE ---");
            System.out.println("1. Mostrar asientos");
            System.out.println("2. Reservar asiento");
            System.out.println("3. Cancelar reserva");
            System.out.println("4. Contar asientos");
            System.out.println("5. Salir");

            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();

            if (opcion == 1) {

                for (int i = 0; i < 8; i++) {
                    for (int j = 0; j < 10; j++) {
                        System.out.print(asientos[i][j] + " ");
                    }
                    System.out.println();
                }

                System.out.println("0 = Libre | 1 = Ocupado");

            } else if (opcion == 2) {

                System.out.print("Introduce la fila (1-8): ");
                fila = sc.nextInt() - 1;

                System.out.print("Introduce la columna (1-10): ");
                columna = sc.nextInt() - 1;

                if (fila >= 0 && fila < 8 && columna >= 0 && columna < 10) {

                    if (asientos[fila][columna] == 0) {
                        asientos[fila][columna] = 1;
                        System.out.println("Reserva realizada.");
                    } else {
                        System.out.println("Ese asiento ya esta ocupado.");
                    }

                } else {
                    System.out.println("Asiento no valido.");
                }

            } else if (opcion == 3) {

                System.out.print("Introduce la fila (1-8): ");
                fila = sc.nextInt() - 1;

                System.out.print("Introduce la columna (1-10): ");
                columna = sc.nextInt() - 1;

                if (fila >= 0 && fila < 8 && columna >= 0 && columna < 10) {

                    if (asientos[fila][columna] == 1) {
                        asientos[fila][columna] = 0;
                        System.out.println("Reserva cancelada.");
                    } else {
                        System.out.println("Ese asiento ya esta libre.");
                    }

                } else {
                    System.out.println("Asiento no valido.");
                }

            } else if (opcion == 4) {

                int libres = 0;
                int ocupados = 0;

                for (int i = 0; i < 8; i++) {
                    for (int j = 0; j < 10; j++) {

                        if (asientos[i][j] == 0) {
                            libres++;
                        } else {
                            ocupados++;
                        }
                    }
                }

                System.out.println("Asientos libres: " + libres);
                System.out.println("Asientos ocupados: " + ocupados);

            } else if (opcion != 5) {
                System.out.println("Opcion no valida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}