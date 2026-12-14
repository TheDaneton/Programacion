
import java.util.Scanner;

public class Array12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[5];
        int[] resultado = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Introduce un numero: ");
            numeros[i] = sc.nextInt();

            resultado[i] = numeros[i] * 2;
        }

        System.out.println("Segundo array:");

        for (int i = 0; i < 5; i++) {
            System.out.println(resultado[i]);
        }

        sc.close();
    }
}
