import java.util.Scanner;

public class Ejercicio15 {

    public static final int BASE = 10;

    public static void main(String[] args) {

        int numero;
        int ultimoDigito;
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce un número entero: ");
        numero = teclado.nextInt();

        ultimoDigito = Math.abs(numero % BASE);

        System.out.printf("El último dígito del número introducido es el %d\n", ultimoDigito);

        teclado.close();
    } 

}
