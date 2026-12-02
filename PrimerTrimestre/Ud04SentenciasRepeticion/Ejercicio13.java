import java.util.Scanner;
public class Ejercicio13 {

    public static void main(String[] args) {

        int numero;
        int divisor;
        boolean primo;
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduzca un número entero: ");
        numero = teclado.nextInt();

        primo = numero > 1;
        divisor = 2;

        while (primo && divisor <= numero / divisor) {
            if (numero % divisor == 0) {
                primo = false;
            }

            divisor++;
        }

        if (primo) {
        System.out.println("El número es primo");
        } else {
        System.out.println("El número no es primo");
        }
        teclado.close();
    }
}
