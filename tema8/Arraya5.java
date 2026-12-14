import java.util.Scanner;

public class Arraya5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[3][4];
        int[][] transpuesta = new int[4][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Introduce un numero: ");
                matriz[i][j] = sc.nextInt();

                transpuesta[j][i] = matriz[i][j];
            }
        }

        System.out.println("Matriz original:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("Matriz transpuesta:");

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(transpuesta[i][j] + "\t");
            }
            System.out.println();
        }

        sc.close();
    }
}