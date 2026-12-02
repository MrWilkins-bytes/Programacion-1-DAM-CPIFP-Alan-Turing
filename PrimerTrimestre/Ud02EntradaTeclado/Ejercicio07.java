import java.util.Locale;
import java.util.Scanner;
public class Ejercicio07 {
    
    // Declaramos constantes para facilitar el uso y lectura del código.
    public static final String TITULO = "Área de un rectángulo";
    public static final String LINEA = "---------------------";

    public static void main(String[] args) {
        
        // Declaramos variables
        float base;
        float altura;
        Scanner teclado = new Scanner(System.in).useLocale(Locale.ENGLISH);

        // Mostramos el título
        System.out.printf("%s\n%s\n", TITULO, LINEA);

        // Pedimos datos al usuario
        System.out.print("Introduzca la longitud de la base (cm): ");
        base = teclado.nextFloat();
        System.out.print("Introduzca la altura (cm): ");
        altura = teclado.nextFloat();

        // Mostramos resultado.
        System.out.printf("El área de un rectángulo es %.1f cm^2\n", base * altura);
        teclado.close();
    }


}
