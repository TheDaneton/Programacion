
import java.util.Scanner;

public class Array11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros1 = new int[5];
        int[] numeros2 = new int[5];
        int[] numeros3 = new int[10];

        for (int i = 0; i < 5; i++) {
            System.out.print("Numero del primer array: ");
            numeros1[i] = sc.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            System.out.print("Numero del segundo array: ");
            numeros2[i] = sc.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            numeros3[i] = numeros1[i];
            numeros3[i + 5] = numeros2[i];
        }

        System.out.println("Array final:");

        for (int i = 0; i < 10; i++) {
            System.out.println(numeros3[i]);
        }

        sc.close();
    }
}
