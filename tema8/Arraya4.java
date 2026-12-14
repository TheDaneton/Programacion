import java.util.Scanner;

public class Arraya4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[4][4];
        int sumaTotal = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Introduce un numero: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < 4; i++) {
            int sumaFila = 0;

            for (int j = 0; j < 4; j++) {
                sumaFila += matriz[i][j];
            }

            System.out.println("Suma de la fila " + (i + 1) + ": " + sumaFila);
        }

        for (int j = 0; j < 4; j++) {
            int sumaColumna = 0;

            for (int i = 0; i < 4; i++) {
                sumaColumna += matriz[i][j];
            }

            System.out.println("Suma de la columna " + (j + 1) + ": " + sumaColumna);
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                sumaTotal += matriz[i][j];
            }
        }

        System.out.println("Suma total: " + sumaTotal);

        sc.close();
    }
}