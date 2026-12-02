import java.util.Scanner;

public class Ejercicio16 {
    
    public static final int MAXIMO = 99999;

    public static void main(String[] args) {
        
        int numero;
        int primerDigito;
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce un número entero (de 5 cifras como máximo): ");
        numero = teclado.nextInt();

        if (numero < 0 || numero > MAXIMO) {
            System.out.println("El número debe ser positivo y de 5 cifras como máximo.");
        } else {
            if (numero < 10) {
                primerDigito = numero;
            } else if (numero < 100) {
                primerDigito = numero / 10;
            } else if (numero < 1000) {
                primerDigito = numero / 100;
            } else if (numero < 10000) {
                primerDigito = numero / 1000;
            } else {
                primerDigito = numero / 10000;
            }
            System.out.printf("El primer dígito del número introducido es el %d.\n", primerDigito);
        }
        teclado.close();
    }

}
