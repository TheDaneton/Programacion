import java.util.Scanner;

public class Arraya10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char[][] tablero = new char[3][3];

        boolean ganador = false;
        int turnos = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = '-';
            }
        }

        while (!ganador && turnos < 9) {

            char jugador;

            if (turnos % 2 == 0) {
                jugador = 'X';
            } else {
                jugador = 'O';
            }

            System.out.println("Turno del jugador " + jugador);

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(tablero[i][j] + " ");
                }
                System.out.println();
            }

            System.out.print("Introduce la fila (1-3): ");
            int fila = sc.nextInt() - 1;

            System.out.print("Introduce la columna (1-3): ");
            int columna = sc.nextInt() - 1;

            if (fila >= 0 && fila < 3 && columna >= 0 && columna < 3
                    && tablero[fila][columna] == '-') {

                tablero[fila][columna] = jugador;
                turnos++;

                // Comprobar filas y columnas
                for (int i = 0; i < 3; i++) {

                    if (tablero[i][0] == jugador
                            && tablero[i][1] == jugador
                            && tablero[i][2] == jugador) {
                        ganador = true;
                    }

                    if (tablero[0][i] == jugador
                            && tablero[1][i] == jugador
                            && tablero[2][i] == jugador) {
                        ganador = true;
                    }
                }

                // Comprobar diagonales
                if (tablero[0][0] == jugador
                        && tablero[1][1] == jugador
                        && tablero[2][2] == jugador) {
                    ganador = true;
                }

                if (tablero[0][2] == jugador
                        && tablero[1][1] == jugador
                        && tablero[2][0] == jugador) {
                    ganador = true;
                }

            } else {
                System.out.println("Posicion no valida. Intentalo otra vez.");
            }

            if (ganador) {
                System.out.println("Ha ganado el jugador " + jugador);
            }
        }

        if (!ganador) {
            System.out.println("Empate.");
        }

        System.out.println("Tablero final:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}