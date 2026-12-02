import java.util.Scanner ;
import java.util.Locale ;
public class Ejercicio09 {
    
    public static void main(String[] args) {

        // Declaramos variables.
        double x;
        double y;
        Scanner teclado = new Scanner(System.in).useLocale(Locale.ENGLISH) ;

        // Pedimos al usuario datos.
        System.out.print("Introduzca el primer número: ");
        x = teclado.nextFloat();
        System.out.print("Introduzca el segundo número: ");
        y = teclado.nextFloat();

        // Mostramos el resultado cambiando '.' por ','.
        System.out.printf("x = %s\n", Double.toString(x).replace('.', ','));
        System.out.printf("x = %s\n", Double.toString(y).replace('.', ','));
        System.out.printf("x + y = %s\n", Double.toString(x + y).replace('.', ','));
        System.out.printf("x - y = %s\n", Double.toString(x - y).replace('.', ','));
        System.out.printf("x / y = %s\n", Double.toString(x / y).replace('.', ','));
        System.out.printf("x * y = %s\n", Double.toString(x * y).replace('.',','));
        teclado.close();
    }
}