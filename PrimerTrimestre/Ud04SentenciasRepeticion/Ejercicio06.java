import java.util.Scanner;

public class Ejercicio06 {
    
    public static final String TITULO = "\033[1mNÚMERO DE DÍGITOS DE UN NÚMERO";

    public static void main(String[] args) {
        
        int numero;
        int valor;
        int digitos;
        Scanner teclado = new Scanner(System.in);

        System.out.println(TITULO);
        System.out.print("Introduzca un número entero: ");
        numero = teclado.nextInt();

        valor = numero;
        digitos = 0;

        if (valor == 0) {
            digitos = 1;
        }

        while (valor != 0) {
            valor = valor / 10;
            digitos++;
        }
        System.out.println(numero + " tiene " + digitos + " dígito/s.");
        teclado.close();
    }

}
