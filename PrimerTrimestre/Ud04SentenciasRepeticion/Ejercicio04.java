import java.util.Scanner;

public class Ejercicio04 {

  public static final int CLAVE = 8888;
  public static final int OPORTUNIDADES = 4;

  public static void main(String[] args) {

    int intentos;
    int claveIntroducida;
    boolean abierta;
    Scanner teclado = new Scanner(System.in);

    intentos = 0;
    abierta = false;

    while (intentos < OPORTUNIDADES && !abierta) { // !abierta = true y si intentos = true. Entonces true y true pues se ejecuta el while.
      System.out.print("Introduce la clave de la caja fuerte: ");
      claveIntroducida = teclado.nextInt();
      intentos = intentos + 1;

      if (claveIntroducida == CLAVE) {
        abierta = true;
        System.out.println("\033[31mSe ha abierto la caja fuerte\033[0m");
      } else {
        System.out.println("Clave incorrecta");
      }
    }

    if (!abierta) {
      System.out.println("Lo siento, ha agotado las 4 oportunidades.");
      System.out.println("Se ha emitido un aviso a la policía.");
    }
    teclado.close();
  }
}