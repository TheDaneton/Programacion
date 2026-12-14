
public class Array20 {
    public static void main(String[] args) {

        char[] vocales = new char[100];
        char[] letras = {'a', 'e', 'i', 'o', 'u'};
        int[] frecuencia = new int[5];

        for (int i = 0; i < 100; i++) {
            int posicion = (int) (Math.random() * 5);
            vocales[i] = letras[posicion];
        }

        for (int i = 0; i < 100; i++) {
            for (int j = 0; j < 5; j++) {
                if (vocales[i] == letras[j]) {
                    frecuencia[j]++;
                }
            }
        }

        for (int i = 0; i < 5; i++) {
            System.out.println(letras[i] + ": " + frecuencia[i]);
        }
    }
}
