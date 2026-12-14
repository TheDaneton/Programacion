
import java.util.Scanner;

public class Array23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] nombres = new String[10];
        int[] stock = new int[10];
        double[] precios = new double[10];

        int cantidad = 0;
        int opcion;

        do {
            System.out.println("\n--- TIENDA ---");
            System.out.println("1. Dar de alta producto");
            System.out.println("2. Buscar producto");
            System.out.println("3. Modificar producto");
            System.out.println("4. Salir");
            System.out.print("Elige una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    if (cantidad < 10) {
                        System.out.print("Nombre: ");
                        nombres[cantidad] = sc.nextLine();

                        System.out.print("Stock: ");
                        stock[cantidad] = sc.nextInt();

                        System.out.print("Precio: ");
                        precios[cantidad] = sc.nextDouble();
                        sc.nextLine();

                        cantidad++;

                        System.out.println("Producto añadido.");
                    } else {
                        System.out.println("La tienda esta llena.");
                    }
                    break;

                case 2:
                    System.out.print("Nombre del producto: ");
                    String buscar = sc.nextLine();

                    int posicion = -1;

                    for (int i = 0; i < cantidad; i++) {
                        if (nombres[i].equalsIgnoreCase(buscar)) {
                            posicion = i;
                        }
                    }

                    if (posicion != -1) {
                        System.out.println("Nombre: " + nombres[posicion]);
                        System.out.println("Stock: " + stock[posicion]);
                        System.out.println("Precio: " + precios[posicion]);
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                    break;

                case 3:
                    System.out.print("Producto a modificar: ");
                    String modificar = sc.nextLine();

                    int pos = -1;

                    for (int i = 0; i < cantidad; i++) {
                        if (nombres[i].equalsIgnoreCase(modificar)) {
                            pos = i;
                        }
                    }

                    if (pos != -1) {
                        System.out.print("Nuevo stock: ");
                        stock[pos] = sc.nextInt();

                        System.out.print("Nuevo precio: ");
                        precios[pos] = sc.nextDouble();
                        sc.nextLine();

                        System.out.println("Producto modificado.");
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                    break;

                case 4:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 4);

        sc.close();
    }
}
