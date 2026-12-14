
import java.util.Scanner;

public class Array13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[5];
        int[] doble = new int[5];
        int[] ordenados = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Introduce un numero: ");
            numeros[i] = sc.nextInt();

            doble[i] = numeros[i] * 2;
            ordenados[i] = doble[i];
        }

        for (int i = 0; i < 5; i++) {
            for (int j = i + 1; j < 5; j++) {
                if (ordenados[i] > ordenados[j]) {
                    int aux = ordenados[i];
                    ordenados[i] = ordenados[j];
                    ordenados[j] = aux;
                }
            }
        }

        System.out.println("Numeros ordenados:");

        for (int i = 0; i < 5; i++) {
            System.out.println(ordenados[i]);
        }

        sc.close();
    }
}
