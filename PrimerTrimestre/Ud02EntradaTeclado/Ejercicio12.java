import java.util.Scanner;
import java.text.DecimalFormat;
import java.util.Locale;
public class Ejercicio12 {
    
    // Creamos constantes para facilitar el uso y lectura del código.
    public static final float PESO_PRIMER_EXAMEN = 0.60f;
    public static final float PESO_SEGUNDO_EXAMEN = 0.40f;

    public static void main(String[] args) {

        // Declaro variables que usaremos en el ejercicio.
        float notaPrimerExamen;
        float notaTrimestre;
        float notaSegundoExamen;

        Scanner teclado = new Scanner(System.in).useLocale(Locale.ENGLISH);

        // Aquí uso DecimalFormat para que en el resultado si no hace falta poner los decimales
        // pues que no los ponga. "0.##" el 0 = obligatorio, .## = opcional.
        DecimalFormat formato = new DecimalFormat("0.##");

        // Pedimos al usuario datos necesarios
        System.out.print("Introduzca la nota del primer examen: ");
        notaPrimerExamen = teclado.nextFloat();
        System.out.print("¿Qué nota quiere sacar en el trimestre? ");
        notaTrimestre = teclado.nextFloat();

        // Calculo para saber que nota habría que sacar para tener la nota deseada al final del trimestre.
        notaSegundoExamen = (notaTrimestre - (notaPrimerExamen * PESO_PRIMER_EXAMEN)) / PESO_SEGUNDO_EXAMEN;

        // Resultado
        System.out.printf("Para tener un %s en el trimestre necesita sacar un %s en el segundo examen.",
                formato.format(notaTrimestre), formato.format(notaSegundoExamen));
        teclado.close();
    }

}
