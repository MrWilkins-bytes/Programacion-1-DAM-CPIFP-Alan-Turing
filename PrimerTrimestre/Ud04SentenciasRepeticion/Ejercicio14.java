import java.util.Scanner;

public class Ejercicio14 {
    
    public static final int NUMEROS_SIGUIENTES = 100;

    public static void main(String[] args) {
        
        int numero;
        int indice;
        int suma;
        Scanner teclado = new Scanner(System.in);

        do {
            System.out.print("Introduce un número entero positivo: ");
            numero = teclado.nextInt();

            if (numero <= 0) {
                System.out.println("Número introducido incorrecto, debe introducir un número positivo.");
            }
        } while (numero <= 0);

        suma = 0;

        for (indice = 0; indice < NUMEROS_SIGUIENTES; indice++) {
            suma += numero + indice;
        }

        System.out.println("La suma de los " + NUMEROS_SIGUIENTES + " números siguientes a " + numero + " es " + suma);
        teclado.close();
    }

}
