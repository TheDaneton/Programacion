import java.util.Scanner;

public class Arraya3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[3][4];

        int mayor = 0;
        int menor = 0;

        int filaMayor = 0;
        int columnaMayor = 0;

        int filaMenor = 0;
        int columnaMenor = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Introduce un numero: ");
                matriz[i][j] = sc.nextInt();

                if (i == 0 && j == 0) {
                    mayor = matriz[i][j];
                    menor = matriz[i][j];
                }

                if (matriz[i][j] > mayor) {
                    mayor = matriz[i][j];
                    filaMayor = i;
                    columnaMayor = j;
                }

                if (matriz[i][j] < menor) {
                    menor = matriz[i][j];
                    filaMenor = i;
                    columnaMenor = j;
                }
            }
        }

        System.out.println("Mayor: " + mayor);
        System.out.println("Posicion: " + filaMayor + ", " + columnaMayor);

        System.out.println("Menor: " + menor);
        System.out.println("Posicion: " + filaMenor + ", " + columnaMenor);

        sc.close();
    }
}