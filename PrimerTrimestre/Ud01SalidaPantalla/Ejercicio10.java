// Escribe un programa en Java que muestre el siguiente panel, con toda la información dentro de un marco 
// de líneas dobles formado por caracteres Unicode:
// Mantén todas las líneas con el mismo ancho y los bordes alineados.
// Utiliza modificadores de formato para ajustar el ancho de los textos. Coloca los códigos ANSI fuera del texto
// cuyo ancho estás ajustando.
// Todos los datos son fijos y se escriben directamente en el código. No debes solicitar datos al usuario ni
// utilizar bucles o condicionales.
// Nota: configura en la terminal una fuente monoespaciada compatible con estos caracteres. Los emojis pueden 
// ocupar un ancho diferente según el terminal.

public class Ejercicio10 {

    /* Declaro estas variables principalmente para tener el codigo mucho más limpio y fácil de mirar, y también prevenir tener que repetir muchas
    estructuras que son iguales. */

  public static final String RESET = "\u001B[0m";
  public static final String COLOR_MARCO = "\u001B[38;2;70;140;255m";
  public static final String COLOR_TITULO = "\u001B[38;2;80;220;255m";
  public static final String COLOR_COMUNICACION = "\u001B[38;2;80;220;120m";
  public static final String COLOR_BATERIA = "\u001B[38;2;255;165;60m";
  public static final String COLOR_AVISO = "\u001B[38;2;255;210;60m";
  public static final String COLOR_TEXTO = "\u001B[38;2;255;255;255m";

  public static final String SUP_IZQ = "╔";
  public static final String SUP_DER = "╗";
  public static final String INF_IZQ = "╚";
  public static final String INF_DER = "╝";
  public static final String VERTICAL = "║";
  public static final String CRUCE_IZQ = "╠";
  public static final String CRUCE_DER = "╣";
  public static final String LINEA = "══════════════════════════════════════════";

  public static final String COHETE = "🚀";
  public static final String TRIPULANTE = "🧑";
  public static final String PLANETA = "🌍";
  public static final String ANTENA = "📡";
  public static final String PILA = "🔋";
  public static final String TERMOMETRO = "🌡";
  public static final String SIRENA = "🚨";

  public static final String BORDE = "%s%s%s%s%s\n";
  public static final String FILA = "%s%s%s %s %s%-38s%s%s%s%s\n";

  public static void main(String[] args) {
    
    System.out.printf(BORDE, COLOR_MARCO, SUP_IZQ, LINEA, SUP_DER, RESET);
    System.out.printf("%s%s%s%29s%13s%s%s%s%s\n", COLOR_MARCO, VERTICAL, COLOR_TITULO, "ESTACIÓN ESPACIAL", "", RESET, COLOR_MARCO, VERTICAL, RESET);
    System.out.printf(BORDE, COLOR_MARCO, CRUCE_IZQ, LINEA, CRUCE_DER, RESET);
    System.out.printf(FILA, COLOR_MARCO, VERTICAL, RESET, COHETE, COLOR_TEXTO, "Nave: Explorador Java", RESET, COLOR_MARCO, VERTICAL, RESET);
    System.out.printf("%s%s%s %s %sTripulación: %d personas%15s%s%s%s%s\n", COLOR_MARCO, VERTICAL, RESET, TRIPULANTE, COLOR_TEXTO, 4, "", RESET, COLOR_MARCO, VERTICAL, RESET);
    System.out.printf(FILA, COLOR_MARCO, VERTICAL, RESET, PLANETA, COLOR_TEXTO, "Destino: Tierra", RESET, COLOR_MARCO, VERTICAL, RESET);
    System.out.printf(FILA, COLOR_MARCO, VERTICAL, RESET, ANTENA, COLOR_COMUNICACION, "Comunicación: activa", RESET, COLOR_MARCO, VERTICAL, RESET);
    System.out.printf("%s%s%s %s %sBatería: %d%%%26s%s%s%s%s\n", COLOR_MARCO, VERTICAL, RESET, PILA, COLOR_BATERIA, 85, "", RESET, COLOR_MARCO, VERTICAL, RESET);
    System.out.printf("%s%s%s %s %sTemperatura interior: %.1f °C%10s%s%s%s%s\n", COLOR_MARCO, VERTICAL, RESET, TERMOMETRO, COLOR_TEXTO, 22.5, "", RESET, COLOR_MARCO, VERTICAL, RESET);
    System.out.printf(BORDE, COLOR_MARCO, CRUCE_IZQ, LINEA, CRUCE_DER, RESET);
    System.out.printf("%s%s%s %s %sAviso: combustible al %d%%%13s%s%s%s%s\n", COLOR_MARCO, VERTICAL, RESET, SIRENA, COLOR_AVISO, 20, "", RESET, COLOR_MARCO, VERTICAL, RESET);
    System.out.printf(BORDE, COLOR_MARCO, INF_IZQ, LINEA, INF_DER, RESET);
  }
}