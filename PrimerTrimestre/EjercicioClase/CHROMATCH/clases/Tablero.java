package clases;

public class Tablero {

    private static final int VACIO = 0;

    private static final String SIMBOLO_FICHA = "\u25CF";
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
            throw new IllegalArgumentException("\n**Error: la dimensión del tablero debe estar comprendida entre 5 y 10.");
        }
    }

    /**
     * Al ser cuadrada cualquiera de las dimensiones son iguales.
     * @return
     */
    public int getDimension() {
        return this.tablero.length;
    }

    /**
     * 
     * @param fila
     * @param columna
     * @return
     */
    private boolean checkCoordenadas(int fila, int columna) {
        return ((fila >= 0) && (fila < tablero.length)) && 
            ((columna >= 0) && (columna < tablero[fila].length));
    }

    /**
     * 
     * @param fila
     * @param columna
     * @return
     */
    public boolean esVacia(int fila, int columna) {
        return checkCoordenadas(fila, columna) && tablero[fila][columna] == VACIO;
    }

    /**
     * 
     * @param fila
     * @param columna
     */
    private void colocarFicha(int fila, int columna) {
        if (esVacia(fila, columna)) {
            tablero[fila][columna] = (int) ((Math.random() * 5) + 1);
        }
    }

    /**
     * Rellena con una ficha las celdas vacías
     */
    public void rellenarHuecos() {

        for (int fila = 0; fila < tablero.length; fila++) {
            for (int columna = 0; columna < tablero[fila].length; columna++) {
                    colocarFicha(fila, columna);
            }
        }
    }

    /**
     * 
     * @param ladoIzq
     * @param ladoDer
     */
    private void dibujarLinea(String ladoIzq, String ladoDer) {
        System.out.printf("   %s", ladoIzq);
        for(int i = 0; i < this.tablero.length; i++) {
            System.out.print("\u2500\u2500\u2500");
        }
        System.out.println(ladoDer);
    }

    /**
     * Muestra el tablero entero.
     */
    public void mostrarTablero() {

        System.out.print(BORRAR);

        int color;

        System.out.print("\n    ");
        for (int i = 0; i < tablero.length; i++) {
            System.out.printf(" %c ", i + 65);
        }

        // Dibujamos la línea de separación superior
        System.out.println();
        dibujarLinea("┌","┐");

        // Dibujamos el interior del tablero y las fichas
        for (int fila = 0; fila < tablero.length; fila++) {
            System.out.printf(" %d │", fila + 1);
                for (int columna = 0; columna < tablero[fila].length; columna++) {
                    color = this.tablero[fila][columna];
                    System.out.printf(" %s%s%s ", COLORES[color], (color == VACIO)?SIMBOLO_VACIO:SIMBOLO_FICHA, RESET);
            }
            System.out.println("│");
        }
        
        // Dibujamos la línea de separación inferior
        dibujarLinea("└", "┘");
        System.out.println();
    }

    public int obtenerFicha(int fila, int columna) {
        if (!checkCoordenadas(fila, columna)) {
            throw new IllegalArgumentException("Coordenadas no válidas");
        }
        return tablero[fila][columna];
    }

}