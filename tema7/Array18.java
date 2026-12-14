
import java.util.Scanner;

public class Array18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce una frase: ");
        String frase = sc.nextLine();

        int contador = 0;

        for (int i = 0; i < frase.length(); i++) {
            if (Character.isUpperCase(frase.charAt(i))) {
                contador++;
            }
        }

        System.out.println("Numero de mayusculas: " + contador);

        sc.close();
    }
}
