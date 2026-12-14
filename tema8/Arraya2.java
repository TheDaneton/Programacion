import java.util.Scanner;

public class Arraya2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[4][5];
        int suma = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Introduce un numero: ");
                matriz[i][j] = sc.nextInt();

                suma = suma + matriz[i][j];
            }
        }

        System.out.println("La suma total es: " + suma);

        sc.close();
    }
}