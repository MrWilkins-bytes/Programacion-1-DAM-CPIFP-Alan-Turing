import java.util.Locale;
import java.util.Scanner;
import java.lang.Math;

public class Ejercicio05 {
    
    public static final float GRAVEDAD = 9.81f;
    
    public static void main(String[] args) {
        
        float altura;
        float tiempo;
        Scanner teclado = new Scanner(System.in).useLocale(Locale.ENGLISH);

        System.out.println("Cálculo del tiempo de caída de un objeto");
        
        System.out.print("Introduce la altura (en metros) desde la que cae el objeto: ");
        altura = teclado.nextInt();

        if ( altura < 0) {
            System.out.println("La altura introducida no es correcta.");
        } else {
        tiempo = (float) Math.sqrt(2 * altura / GRAVEDAD);
        System.out.printf("El objeto tarda %2.f segundos", tiempo);
        }
        teclado.close();
    }

}
