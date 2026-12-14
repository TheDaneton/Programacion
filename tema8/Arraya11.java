import java.util.Scanner;

public class Arraya11 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[][] notas = new double[5][4];

        double mejorMedia = 0;
        int mejorAlumno = 0;

        for (int i = 0; i < 5; i++) {
            System.out.println("Alumno " + (i + 1));

            for (int j = 0; j < 4; j++) {
                System.out.print("Nota de la asignatura " + (j + 1) + ": ");
                notas[i][j] = sc.nextDouble();
            }
        }

        System.out.println("Media de cada alumno:");

        for (int i = 0; i < 5; i++) {

            double suma = 0;

            for (int j = 0; j < 4; j++) {
                suma += notas[i][j];
            }

            double media = suma / 4;

            System.out.println("Alumno " + (i + 1) + ": " + media);

            if (i == 0 || media > mejorMedia) {
                mejorMedia = media;
                mejorAlumno = i + 1;
            }
        }

        System.out.println("Media de cada asignatura:");

        for (int j = 0; j < 4; j++) {

            double suma = 0;

            for (int i = 0; i < 5; i++) {
                suma += notas[i][j];
            }

            System.out.println("Asignatura " + (j + 1) + ": " + suma / 5);
        }

        System.out.println("Mejor alumno: " + mejorAlumno);
        System.out.println("Su media es: " + mejorMedia);

        System.out.println("Tabla de notas:");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(notas[i][j] + "\t");
            }
            System.out.println();
        }

        sc.close();
    }
}