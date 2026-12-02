import java.util.Scanner;

public class Ejercicio04 {

    public static final int CANTIDAD = 10;
    public static final int MINIMO = 1;
    public static final int MAXIMO = 100;

    public static void main(String[] args) {
        
        int[] vector;
        Scanner teclado = new Scanner(System.in);
        
        vector = leer(teclado);
        mostrar(vector);

        teclado.close();
    }

    private static int[] leer(Scanner teclado) {

        int[] vector;
        vector = new int[CANTIDAD];
        int indice;
        int numero;

        for(indice = 0; indice < vector.length; indice++) {

            System.out.print("Introduce " + CANTIDAD + " números enteros comprendidos entre " + MINIMO + " y " + MAXIMO + ":");
            numero = teclado.nextInt();

            while (numero < MINIMO || numero > MAXIMO) {
                System.out.print("Numero incorrecto. Introduce otro: ");
                numero = teclado.nextInt();
            }
            vector[indice] = numero;
        }

        return vector;
    }

    private static void mostrar(int[] vector) {

        int indice;
        System.out.println("Los números introducidos son:");

        for(indice = 0; indice < vector.length; indice++) {
            System.out.print(vector[indice]);

            if (indice < vector.length - 1) {
                System.out.print(" ");
            }
        }
    }
    
}