import java.util.Scanner;
import java.util.Locale;

public class Ejercicio14 {
    
    // Creamos constantes para facilitar el uso y lectura del código.
    public static final int KILOMETROS_REFERENCIA = 100;
    public static final String TITULO = "Coste del viaje";
    public static final String SEPARADOR = "---------------";

    public static void main(String[] args) {
        
        // Declaramos los variables que vayamos a usar en el ejercicio
        float kilometros;
        float consumo;
        float precioCombustible;
        float combustibleNecesario;
        float precioViaje;
        Scanner teclado = new Scanner(System.in).useLocale(Locale.ENGLISH);

        System.out.printf("\n%s\n%s\n", TITULO, SEPARADOR);

        // Pedimos los datos al usuario
        System.out.print("Distancia que va a recorrer (km): ");
        kilometros = teclado.nextInt();
        System.out.print("Consumo medio del vehículo (1/100 km): ");
        consumo = teclado.nextFloat();
        System.out.print("Precio del combustible (€/l): ");
        precioCombustible = teclado.nextFloat();

        // Calculamos el resultado y lo mostramos
        combustibleNecesario = (kilometros / KILOMETROS_REFERENCIA) * consumo;
        precioViaje = combustibleNecesario * precioCombustible;
        System.out.printf("\nCombustible necesario: %.2f litros\n", combustibleNecesario);
        System.out.printf("Coste del viaje: %.2f €\n", precioViaje);
        teclado.close();
    }

}
