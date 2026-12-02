import java.util.Locale;
import java.util.Scanner;
public class Ejercicio10 {

    // Creamos constantes para facilitar la lectura del código y uso. 
    public static final float IVA = 0.21f;
    public static final char EURO = '€';
    public static final String SEPARADOR = "--------------------------";
    public static final String FILA = "%-18s%5s %c\n";


    public static void main(String[] args) {

        // Declaramos variables.
        float precio ;
        float ivaPrecio ;
        float total;
        Scanner teclado = new Scanner(System.in).useLocale(Locale.ENGLISH);

        // Pedimos datos al usuario.
        System.out.print("\nIntroduzca la base imponible (precio del articulo sin IVA): ");
        precio = teclado.nextFloat();

        // Calculamos el iva del producto
        ivaPrecio = precio * IVA ;
        // Calculamos el total con IVA incluido
        total = precio + ivaPrecio;

        // Mostramos el ticket
        System.out.printf(FILA, "Base imponible", String.format(Locale.ENGLISH, "%.2f",precio).replace('.', ','), EURO);
        System.out.printf(FILA, "IVA (21%)", String.format(Locale.ENGLISH, "%.2f",ivaPrecio).replace('.', ','), EURO);
        System.out.println(SEPARADOR);
        System.out.printf("%-18s%5.2f %c\n","Total", total, EURO);
        System.out.println();

        teclado.close();
    }

}