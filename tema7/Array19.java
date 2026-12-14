
import java.util.Scanner;

public class Array19 {

    public static String encriptar(String texto) {
        String resultado = "";

        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);
            resultado += (char) (letra + 3);
        }

        return resultado;
    }

    public static String desencriptar(String texto) {
        String resultado = "";

        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);
            resultado += (char) (letra - 3);
        }

        return resultado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un texto: ");
        String texto = sc.nextLine();

        String cifrado = encriptar(texto);

        System.out.println("Encriptado: " + cifrado);
        System.out.println("Desencriptado: " + desencriptar(cifrado));

        sc.close();
    }
}
