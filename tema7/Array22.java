
import java.util.Scanner;

public class Array22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] nombres = new String[30];
        int[] horas = new int[30];

        for (int i = 0; i < 30; i++) {
            System.out.print("Nombre del empleado: ");
            nombres[i] = sc.nextLine();

            System.out.print("Horas trabajadas: ");
            horas[i] = sc.nextInt();
            sc.nextLine();
        }

        int mayor = 0;
        int menor = 0;

        for (int i = 1; i < 30; i++) {
            if (horas[i] > horas[mayor]) {
                mayor = i;
            }

            if (horas[i] < horas[menor]) {
                menor = i;
            }
        }

        System.out.println("El que mas gana es: " + nombres[mayor]);
        System.out.println("Sueldo: " + (horas[mayor] * 20) + " euros");

        System.out.println("El que menos gana es: " + nombres[menor]);
        System.out.println("Sueldo: " + (horas[menor] * 20) + " euros");

        sc.close();
    }
}
