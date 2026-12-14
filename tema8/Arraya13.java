import java.util.Scanner;

public class Arraya13 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[][] temperaturas = new double[3][7];

        double mayorGlobal = 0;
        int ciudadCalurosa = 0;
        int diaCaluroso = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("Ciudad " + (i + 1));

            for (int j = 0; j < 7; j++) {
                System.out.print("Temperatura del dia " + (j + 1) + ": ");
                temperaturas[i][j] = sc.nextDouble();

                if (i == 0 && j == 0 || temperaturas[i][j] > mayorGlobal) {
                    mayorGlobal = temperaturas[i][j];
                    ciudadCalurosa = i + 1;
                    diaCaluroso = j + 1;
                }
            }
        }

        double sumaTotal = 0;

        for (int i = 0; i < 3; i++) {

            double suma = 0;
            double mayor = temperaturas[i][0];
            double menor = temperaturas[i][0];

            for (int j = 0; j < 7; j++) {

                suma += temperaturas[i][j];
                sumaTotal += temperaturas[i][j];

                if (temperaturas[i][j] > mayor) {
                    mayor = temperaturas[i][j];
                }

                if (temperaturas[i][j] < menor) {
                    menor = temperaturas[i][j];
                }
            }

            System.out.println("\nCiudad " + (i + 1));
            System.out.println("Media: " + suma / 7);
            System.out.println("Temperatura maxima: " + mayor);
            System.out.println("Temperatura minima: " + menor);
        }

        System.out.println("\nDia mas caluroso: " + diaCaluroso);
        System.out.println("Ciudad: " + ciudadCalurosa);
        System.out.println("Temperatura: " + mayorGlobal);

        System.out.println("Media de todas las temperaturas: " + sumaTotal / 21);

        sc.close();
    }
}