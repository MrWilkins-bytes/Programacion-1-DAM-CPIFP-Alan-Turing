import java.util.Locale;
import java.util.Scanner;

public class Ejercicio07 {
    
    public static final int NUMERO_DE_NOTAS = 3;

    public static final int SUFICIENTE = 5;
    public static final int  BIEN = 6;
    public static final int NOTABLE = 7;
    public static final int SOBRESALIENTE = 9;

    public static void main(String[] args) {
        
        float primeraNota;
        float segundaNota;
        float terceraNota;
        float media;
        String calificacion;
        Scanner teclado = new Scanner(System.in).useLocale(Locale.ENGLISH);


        System.out.print("\nIntroduzca la primera nota: ");
        primeraNota = teclado.nextFloat();

        System.out.print("Ahora introduzca la segunda nota: ");
        segundaNota = teclado.nextFloat();
        
        System.out.print("Por último introduzca la tercera nota: ");
        terceraNota = teclado.nextFloat();

        media = (primeraNota + segundaNota + terceraNota) / NUMERO_DE_NOTAS;

        if (media < SUFICIENTE) {
            calificacion = "Insuficiente";
        } else if (media >= SOBRESALIENTE) {
                calificacion = "Sobresaliente";
        } else if (media < BIEN) {
                calificacion = "Suficiente";
        } else if ( media < NOTABLE) {
                    calificacion = "Bien";
        } else {
                calificacion = "Notable";
        }
        System.out.printf("La media es de %.2f\n", media);
        System.out.println(calificacion);
        teclado.close();
    }
}
