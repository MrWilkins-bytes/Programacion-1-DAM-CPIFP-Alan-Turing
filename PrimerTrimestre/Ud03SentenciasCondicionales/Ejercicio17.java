import java.util.Scanner;

public class Ejercicio17 {

    public static void main(String[] args) {
        
        int numero;
        int valor;
        int digitos;
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce un número entero (de 5 cifras como máximo): ");
        numero = teclado.nextInt();

        if (numero < 0) {
            valor = -numero;
        } else {
            valor = numero;
        }

        if (valor < 10) {
            digitos = 1;
        } else if (valor < 100) {
         digitos = 2;
        } else if (valor < 1000) {
            digitos = 3;
        } else if (valor < 10000) {
            digitos = 4;
        } else if (valor < 100000) {
            digitos = 5;
        } else if (valor < 1000000) {
            digitos = 6;
        } else if (valor < 10000000) {
            digitos = 7;
        } else if (valor < 100000000) {
            digitos = 8;
        } else if (valor < 1000000000) {
            digitos = 9;
        } else {
            digitos = 10;
        }

        if (digitos == 1) {
            System.out.printf("El número introducido tiene %d dígito", digitos);
        } else {
            System.out.printf("El número introducido tiene %d dígitos", digitos);
        }
        teclado.close();
    }

}