public class Arraya8 {

    public static void main(String[] args) {

        int[][] matriz = new int[5][5];

        int pares = 0;
        int impares = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {

                matriz[i][j] = (int) (Math.random() * 100) + 1;

                System.out.print(matriz[i][j] + "\t");

                if (matriz[i][j] % 2 == 0) {
                    pares++;
                } else {
                    impares++;
                }
            }

            System.out.println();
        }

        double porcentaje = pares * 100.0 / 25;

        System.out.println("Numeros pares: " + pares);
        System.out.println("Numeros impares: " + impares);
        System.out.println("Porcentaje de pares: " + porcentaje + "%");
    }
}