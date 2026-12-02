import java.util.Scanner;
import java.util.Locale;
public class Ejercicio06 {
    
    // Creamos constante para mejorar la lectura del código.
    public static final int KILOBYTES_POR_MEGABYTE = 1024;

    public static void main(String[] args) {
        
        // Declaramos variables.
        int kilobytes;
        float megabytes;
        Scanner teclado = new Scanner(System.in).useLocale(Locale.ENGLISH);

        // Pedimos datos al usuario.
        System.out.print("Introduzca el número de Kb: ");
        kilobytes = teclado.nextInt();

        // Realizamos el calculo y mostramos el resultado.
        megabytes = (float) kilobytes / KILOBYTES_POR_MEGABYTE;
        System.out.printf("%dKb son %.2fMb", kilobytes, megabytes);
        teclado.close();
    }
}
