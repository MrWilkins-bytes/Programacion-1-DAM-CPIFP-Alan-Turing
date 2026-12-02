import java.util.Locale;
import java.util.Scanner;

/**
 * Ejercicio 6. Calcula la media de tres notas.
 *
 * @author Antonio José Sánchez
 */
public class Ejercicio06 {

  public static final int NUMERO_DE_NOTAS = 3;

  public static void main(String[] args) {

    double primeraNota;
    double segundaNota;
    double terceraNota;
    double media;
    Scanner teclado = new Scanner(System.in).useLocale(Locale.ENGLISH);

    System.out.print("\nIntroduzca la primera nota: ");
    primeraNota = teclado.nextDouble();

    System.out.print("Ahora introduzca la segunda nota: ");
    segundaNota = teclado.nextDouble();

    System.out.print("Por último introduzca la tercera nota: ");
    terceraNota = teclado.nextDouble();

    media = (primeraNota + segundaNota + terceraNota) / NUMERO_DE_NOTAS;

    System.out.printf("La media es de %.2f\n", media);
    System.out.println();
    teclado.close();
  }
}
