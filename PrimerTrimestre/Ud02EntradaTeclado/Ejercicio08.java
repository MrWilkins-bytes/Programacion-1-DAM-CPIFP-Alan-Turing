import java.util.Scanner;
import java.util.Locale;
public class Ejercicio08 {
  
    // Creamos constantes para facilitar el uso y lectura del código.
    public static final String TITULO = "Área de un triángulo";
    public static final String LINEA = "--------------------";

    public static void main(String[] args) {
        
        // Declaramos variables.
        float base;
        float altura;
        float area;
        Scanner teclado = new Scanner(System.in).useLocale(Locale.ENGLISH);

        // Mostramos el título.
        System.out.printf("%s\n%s\n", TITULO, LINEA);

        // Pedimos datos al usuario.
        System.out.print("Introduzca la longitud de la base (cm): ");
        base = teclado.nextFloat();
        System.out.print("Introduzca la altura (cm): ");
        altura = teclado.nextFloat();

        // Realizamos el calculo y mostramos el resultado.
        area = (base * altura) / 2;
        System.out.printf("El área de un triángulo es %.1f cm^2\n", area);
        teclado.close();
    }

}
