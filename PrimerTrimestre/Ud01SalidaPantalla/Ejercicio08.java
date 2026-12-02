// Escribe un programa en Java que muestre un ticket de compra de una papelería con este contenido:

public class Ejercicio08 {

    /* Creo constantes para caracteres o estructuras que se van a repetir para prevenir tener que escribir
    los mismo varias veces */

    public static final String SEPARADOR = "------------------------------------------";
    public static final String EURO = "€";
    public static final String NEGRITA = "\033[1m";
    public static final String RESET = "\033[0m";
    public static final String FILA = "%-9s%19d%12s\n";
    public static void main(String[] args) {
        
        System.out.printf("%s%26s%s\n", NEGRITA, "PAPELERIA JAVA", RESET);
        System.out.println(SEPARADOR);
        System.out.printf("%s%-20s%s%11s%s\n", NEGRITA, "Artículo", "Unidades", "Importe", RESET);
        System.out.println(SEPARADOR);
        System.out.printf(FILA, "Cuaderno", 2, "5,50 " + EURO);
        System.out.printf(FILA, "Boligrafo", 3, "2,40 " + EURO);
        System.out.printf(FILA, "Carpeta", 1, "3,25 " + EURO);
        System.out.println(SEPARADOR);
        System.out.printf("%s%-5s%s%35s\n", NEGRITA,"Total", RESET, "25,95 " +  EURO);
        System.out.println("IVA incluido: 21%");
        System.out.printf("\n%34s", "¡Gracias por tu compra!");

    }

}