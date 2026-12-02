import java.util.Scanner;
import java.util.Locale;

public class Ejercicio03 {
    
    // Declaramos el constante para que la lectura sea más fácil y limpia, no es lo mismo ver 166.386 a ver pesetas
    // gracias a la constante entendemos mejor el código.
    public static final double PESETAS_POR_EURO = 166.386;

    public static void main(String[] args) {
    
        // Declaramos las variables.
        double euros;
        int pesetas;
        Scanner teclado = new Scanner(System.in).useLocale(Locale.ENGLISH); 
        // El Scanner (System.in) permite leer los datos introducidos por teclado.
        // Locale.English permite utilizar el punto (.) como separador decimal.

        // Pedimos al usuario la cantidad de euros.
        System.out.print("introduzca la cantidad de euros que quiere convertir: ");
        euros = teclado.nextDouble();
        pesetas = (int) (euros * PESETAS_POR_EURO); 
        // Casting porque el resultado de la multiplicación es un double
        // y pesetas es un int. Así convertimos el resultado a int,
        // eliminando su parte decimal

        // Mostramos el resultado del ejercicio.
        System.out.printf("%.2f euros son %d pesetas.\n", euros, pesetas);
        teclado.close();
    }

}
