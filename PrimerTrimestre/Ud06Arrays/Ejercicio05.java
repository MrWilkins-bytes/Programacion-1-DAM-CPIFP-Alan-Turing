import java.util.Scanner;

public class Ejercicio05 {
    
    public static final int CANTIDAD = 10;

    public static void main(String[] args) {
        
        int[] vector;
        Scanner teclado = new Scanner(System.in);

        vector = leer(teclado);
        mostrarInverso(vector);

        teclado.close();
    }


    private static int[] leer(Scanner teclado) {
        int[] vector;
        vector = new int[CANTIDAD];
        int indice;

        System.out.println("Por favor, introduzca " + CANTIDAD + " números enteros.");
        System.out.println("Pulse la tecla INTRO después de introducir cada número.");

        for(indice = 0; indice < vector.length; indice++) {
            vector[indice] = teclado.nextInt();
        }

        return vector;
    }

    private static void mostrarInverso(int[] vector) {

        int indice;
        
        System.out.println("Los números introducidos, al revés, son los siguientes:");

        for(indice = vector.length - 1; indice >= 0; indice--) {
            System.out.print(vector[indice]);

            if (indice > 0) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}
