import java.util.Scanner;
import java.util.Locale;
public class Ejercicio05 {

    // Constante para facilitar la lectura del código.
    public static final int KILOBYTES_POR_MEGABYTE = 1024;

    public static void main(String[] args) {
        
        // Declaramos las variables que vamos a utilizar.
        float megabytes;
        float kilobytes;
        Scanner teclado = new Scanner(System.in).useLocale(Locale.ENGLISH);

        // Pedimos datos al usuario.
        System.out.print("Introduzca el número de Mb: ");
        megabytes = teclado.nextFloat();
        
        // Realizamos el resutlado y la mostramos.
        kilobytes = megabytes * KILOBYTES_POR_MEGABYTE;
        System.out.printf("%.2fMb son %.2fKb", megabytes, kilobytes);
        teclado.close();
    }

}
