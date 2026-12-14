
import java.util.Scanner;

public class Array21 {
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

        for (int i = 0; i < 30; i++) {
            int sueldo = horas[i] * 20;

            System.out.println(nombres[i] + " cobra " + sueldo + " euros.");
        }

        sc.close();
    }
}
