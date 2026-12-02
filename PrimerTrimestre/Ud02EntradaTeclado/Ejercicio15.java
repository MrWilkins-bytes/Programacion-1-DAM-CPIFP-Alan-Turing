import java.util.Scanner;
import java.util.Locale;
public class Ejercicio15 {
    
    // Creamos constantes para facilitar el uso y lectura del código.
    public static final String TITULO = "Cuenta del restaurante";
    public static final String SEPARADOR = "----------------------";
    public static final int CALCULADOR_DE_PORCENTAJE = 100;
    public static void main(String[] args) {
        
        // Declaramos los variables que usaremos en el ejercicio
        float cuenta; 
        float propina ; 
        int personas;
        float totalCuenta;
        float totalPropina;
        float costePorPersona;
        Scanner teclado = new Scanner(System.in).useLocale(Locale.ENGLISH);

        System.out.printf("\n%s\n%s\n", TITULO, SEPARADOR);

        // Pedimos los datos necesarios para el ejercicio
        System.out.print("Importe de la cuenta (€): ");
        cuenta = teclado.nextFloat();

        System.out.print("Propina (%): ");
        propina = teclado.nextInt();

        System.out.print("Número de personas: ");
        personas = teclado.nextInt();

        // Calculamos el resultado y lo mostramos por pantalla
        totalPropina = cuenta * (propina / CALCULADOR_DE_PORCENTAJE);
        totalCuenta = cuenta + totalPropina;
        costePorPersona = totalCuenta / personas;
        System.out.printf("\nPropina: %.2f €", totalPropina);
        System.out.printf("\nTotal: %.2f €\n", totalCuenta);
        System.out.printf("Cada persona debe pagar: %.2f €", costePorPersona);
        System.out.println();
        teclado.close();
    }

}
