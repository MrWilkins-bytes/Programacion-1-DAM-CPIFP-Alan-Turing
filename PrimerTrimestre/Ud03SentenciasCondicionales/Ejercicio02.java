import java.util.Scanner;

/**
 * Ejercicio 2. Saluda según la hora del día.
 *
 * @author Antonio José Sánchez
 */
public class Ejercicio02 {

  public static final int HORA_INICIO_MANANA = 6;
  public static final int HORA_FIN_MANANA = 12;

  public static final int HORA_INICIO_TARDE = 13;
  public static final int HORA_FIN_TARDE = 20;

  public static final int HORA_MINIMA = 0;
  public static final int HORA_MAXIMA = 23;

  public static void main(String[] args) {

    int hora;
    Scanner teclado = new Scanner(System.in);

    System.out.print("Introduce una hora del día (0 - 23): ");
    hora = teclado.nextInt();

    if (hora < HORA_MINIMA || hora > HORA_MAXIMA) {
      System.out.println("La hora introducida no es correcta.");
    } else if (hora >= HORA_INICIO_MANANA && hora <= HORA_FIN_MANANA) {
      System.out.println("Buenos días.");
    } else if (hora >= HORA_INICIO_TARDE && hora <= HORA_FIN_TARDE) {
      System.out.println("Buenas tardes.");
    } else {
      System.out.println("Buenas noches.");
    }
    teclado.close();
  }
}