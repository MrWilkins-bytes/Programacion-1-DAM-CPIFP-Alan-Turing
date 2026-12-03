package clases;

public class Tablero {

    private static final int VACIO = 0;

    private static final String SIMBOLO_FICHA = "\ud25CF";
    private static final String SIMBOLO_VACIO = "\u25A1";

    private static final String RESET = "\u001B[0m";
    private static final String BORRAR = "\u001B[H\u001B[2J";

    private static final String[] COLORES = {
            "\u001B[90m",
            "\u001B[91m",
            "\u001B[92m",
            "\u001B[93m",
            "\u001B[94m",
            "\u001B[95m"
    };

    private int[][] tablero;

    /**
     * Crea un tablero de la dimensión indicada
     * @param dimension
     */
    public Tablero(int dimension) {
        if ((dimension >= 5) && (dimension <= 10)) {
        this.tablero = new int[dimension][dimension];
        } else {
            throw new IllegalArgumentException("**Error: la dimensión del tablero debe estar comprendida entre 5 y 10.");
        }
    }

    /**
     * Rellena con una ficha ñas celdas vacías
     */
    public void rellenarHuecos() {

        for (int fila = 0; fila < tablero.length; fila++) {
            for (int columna = 0; columna < tablero[fila].length; columna++) {
                if (this.tablero[fila][columna] == VACIO) {
                    this.tablero[fila][columna] = (int) ((Math.random() * 5) + 1);
                }
            }
        }
    }

    private void dibujarLinea(String ladoIzq, String ladoDer) {
        System.out.printf("\n%s", ladoIzq);
        for(int i = 0; i < this.tablero.length; i++) {
            System.out.print("----");
        }
        System.out.println(ladoDer);
    }

    public void mostrarTablero() {

        int color;

        System.out.print("    ");
        for (int i = 0; i < tablero.length; i++) {
            System.out.printf(" %c ", i + 65);
        }

        // Dibuja,os la línea de separación superior
        System.out.println();
        dibujarLinea("s","s");

        // Dibujamos el interior del tablero y las fichas
        for (int fila = 0; fila < tablero.length; fila++) {

            System.out.printf("%2d", fila + 1);
                for (int columna = 0; columna < tablero[fila].length; columna++) {
                System.out.print(tablero[fila][columna]);
                System.out.printf(" %s%s ", COLORES[color], (color == VACIO)?SIMBOLO_VACIO:SIMBOLO_FICHA);
            }
        }
        
        // Dibujamos la línea de separación inferior
        dibujarLinea("s", "s");
    }
}