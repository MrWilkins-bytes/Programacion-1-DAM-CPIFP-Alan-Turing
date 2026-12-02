// Escribe un programa en Java que muestre por pantalla el siguiente laboratorio de formatos utilizando el número
// entero 42, el decimal 123.4567 y el texto <<Explorador>>.
// Utiliza printf y los modificadores de formato adecuados para reproducir todas las variantes del ejemplo. Los 
// caracteres | delimitan cada resultado y permiten apreciar los espacios de relleno. 
import java.util.Locale;

public class Ejercicio12 {

  public static final String RESET = "\u001B[0m";
  public static final String CIAN = "\u001B[38;2;80;220;255m";
  public static final String AMARILLO = "\u001B[38;2;255;210;60m";

  public static void main(String[] args) {
    
    System.out.printf("%sLABORATORIO DE FORMATOS%s\n", CIAN, RESET);
    System.out.println();

    System.out.printf("%sNÚMERO ENTERO: %d%s\n", CIAN, 42, RESET);
    System.out.println();
    System.out.printf("%-26s|%s%d%s|\n", "Decimal:", AMARILLO, 42, RESET);
    System.out.printf("%-26s|%s%8d%s|\n", "Alineado a la derecha:", AMARILLO, 42, RESET);
    System.out.printf("%-26s|%s%-8d%s|\n", "Alineado a la izquierda:", AMARILLO, 42, RESET);
    System.out.printf("%-26s|%s%08d%s|\n", "Con ceros a la izquierda:", AMARILLO, 42, RESET);
    System.out.printf("%-26s|%s%+d%s|\n", "Con signo positivo:", AMARILLO, 42, RESET);
    System.out.printf("%-26s|%s%x%s|\n", "Hexadecimal:", AMARILLO, 42, RESET);
    System.out.printf("%-26s|%s%o%s|\n", "Octal:", AMARILLO, 42, RESET);
    System.out.println();

    System.out.printf(Locale.ENGLISH, "%sNÚMERO DECIMAL: %.4f%s\n", CIAN, 123.4567, RESET);
    System.out.println();
    System.out.printf(Locale.ENGLISH, "%-26s|%s%.1f%s|\n", "Una cifra decimal:", AMARILLO, 123.4567, RESET);
    System.out.printf(Locale.ENGLISH, "%-26s|%s%.2f%s|\n", "Dos cifras decimales:", AMARILLO, 123.4567, RESET);
    System.out.printf(Locale.ENGLISH, "%-26s|%s%.4f%s|\n", "Cuatro cifras decimales:", AMARILLO, 123.4567, RESET);
    System.out.printf(Locale.ENGLISH, "%-26s|%s%.6e%s|\n", "Notación científica:", AMARILLO, 123.4567, RESET);
    System.out.println();

    System.out.printf("%sTEXTO: %s%s\n", CIAN, "Explorador", RESET);
    System.out.println();
    System.out.printf("%-26s|%s%15s%s|\n", "Alineado a la derecha:", AMARILLO, "Explorador", RESET);
    System.out.printf("%-26s|%s%-15s%s|\n", "Alineado a la izquierda:", AMARILLO, "Explorador", RESET);
    System.out.printf("%-27s|%s%.5s%s|\n", "Cinco primeros caracteres:", AMARILLO, "Explorador", RESET);
  }
}