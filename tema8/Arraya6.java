import java.util.Scanner;

public class Arraya6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[5][5];

        int sumaPrincipal = 0;
        int sumaSecundaria = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Introduce un numero: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        System.out.println("Diagonal principal:");

        for (int i = 0; i < 5; i++) {
            System.out.print(matriz[i][i] + " ");
            sumaPrincipal += matriz[i][i];
        }

        System.out.println("\nDiagonal secundaria:");

        for (int i = 0; i < 5; i++) {
            System.out.print(matriz[i][4 - i] + " ");
            sumaSecundaria += matriz[i][4 - i];
        }

        System.out.println("\nSuma diagonal principal: " + sumaPrincipal);
        System.out.println("Suma diagonal secundaria: " + sumaSecundaria);

        sc.close();
    }
}