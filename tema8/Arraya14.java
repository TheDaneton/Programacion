import java.util.Scanner;

public class Arraya14 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][][] almacen = new int[3][4][5];

        for (int i = 0; i < 3; i++) {
            System.out.println("Almacen " + (i + 1));

            for (int j = 0; j < 4; j++) {
                System.out.println("Estanteria " + (j + 1));

                for (int k = 0; k < 5; k++) {
                    System.out.print("Stock del producto " + (k + 1) + ": ");
                    almacen[i][j][k] = sc.nextInt();
                }
            }
        }

        System.out.print("Que almacen quieres consultar (1-3): ");
        int numeroAlmacen = sc.nextInt() - 1;

        if (numeroAlmacen >= 0 && numeroAlmacen < 3) {

            System.out.println("Contenido del almacen:");

            for (int j = 0; j < 4; j++) {
                System.out.println("Estanteria " + (j + 1));

                for (int k = 0; k < 5; k++) {
                    System.out.println("Producto " + (k + 1) + ": "
                            + almacen[numeroAlmacen][j][k]);
                }
            }

        } else {
            System.out.println("Almacen no valido.");
        }

        System.out.println("\nStock total de cada producto:");

        for (int k = 0; k < 5; k++) {

            int total = 0;

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 4; j++) {
                    total += almacen[i][j][k];
                }
            }

            System.out.println("Producto " + (k + 1) + ": " + total);
        }

        int mayorStock = 0;
        int mejorAlmacen = 0;

        for (int i = 0; i < 3; i++) {

            int total = 0;

            for (int j = 0; j < 4; j++) {
                for (int k = 0; k < 5; k++) {
                    total += almacen[i][j][k];
                }
            }

            if (i == 0 || total > mayorStock) {
                mayorStock = total;
                mejorAlmacen = i + 1;
            }
        }

        System.out.println("\nAlmacen con mas unidades: " + mejorAlmacen);
        System.out.println("Unidades totales: " + mayorStock);

        System.out.println("\nProductos con menos de 10 unidades:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                for (int k = 0; k < 5; k++) {

                    if (almacen[i][j][k] < 10) {
                        System.out.println("Almacen " + (i + 1)
                                + ", estanteria " + (j + 1)
                                + ", producto " + (k + 1)
                                + ": " + almacen[i][j][k]);
                    }
                }
            }
        }

        sc.close();
    }
}