import java.util.Scanner;

public class Arraya15 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[][][] luminosidad = new double[3][4][2];

        for (int i = 0; i < 3; i++) {
            System.out.println("Planta " + (i + 1));

            for (int j = 0; j < 4; j++) {
                System.out.println("Habitacion " + (j + 1));

                for (int k = 0; k < 2; k++) {
                    System.out.print("Luminosidad del sensor " + (k + 1) + " (0-100): ");
                    luminosidad[i][j][k] = sc.nextDouble();

                    while (luminosidad[i][j][k] < 0 || luminosidad[i][j][k] > 100) {
                        System.out.print("Valor incorrecto. Introduce otro: ");
                        luminosidad[i][j][k] = sc.nextDouble();
                    }
                }
            }
        }

        double sumaEdificio = 0;

        for (int i = 0; i < 3; i++) {

            System.out.println("\nPlanta " + (i + 1));

            for (int j = 0; j < 4; j++) {

                double sumaHabitacion = 0;

                for (int k = 0; k < 2; k++) {
                    sumaHabitacion += luminosidad[i][j][k];
                    sumaEdificio += luminosidad[i][j][k];
                }

                double media = sumaHabitacion / 2;

                System.out.println("Habitacion " + (j + 1) + ": " + media);

                if (media < 30) {
                    System.out.println("AVISO: Luminosidad baja.");
                }
            }
        }

        System.out.println("\nMedia de luminosidad del edificio: "
                + sumaEdificio / 24);

        sc.close();
    }
}