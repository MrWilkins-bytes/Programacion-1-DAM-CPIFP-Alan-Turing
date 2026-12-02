import java.util.Scanner;
import java.util.Locale;
public class Ejercicio11 {

    // Declaramos constantes para facilitar el uso y lectura del código.
    public static final String TITULO = "Volumen de un cono";
    public static final String SEPARADOR = "------------------";
    public static final double PI = 3.14159265358979;

    public static void main(String[] args) {

        // Declaramos variables necesarios para este ejercicio
        float altura;
        float radio; 
        double volumen;
        Scanner teclado = new Scanner(System.in).useLocale(Locale.ENGLISH);

        // Pedimos datos al usuario para el volumen de un cono
        System.out.printf("\n%s\n%s\n", TITULO, SEPARADOR);
        System.out.print("Introduzca la altura (cm): ");
        altura = teclado.nextFloat();
        System.out.print("Introduzca el radio de la base (cm): ");
        radio = teclado.nextFloat();

        // Calculamos el volumen del cono
        volumen = (((radio * radio) * altura) * PI) / 3;

        // Mostramos el resultado
        System.out.printf("El volumen del cono es de %s cm^3", Double.toString(volumen).replace('.',','));
        System.out.println();
        // Hago esto porque al tener el ordenador en casa en ingles los resultados me salen con '.' y no con ','
        // en los ordenadores en clase no me haría falta hacer el replace. (CREO)
        teclado.close();
    }

}