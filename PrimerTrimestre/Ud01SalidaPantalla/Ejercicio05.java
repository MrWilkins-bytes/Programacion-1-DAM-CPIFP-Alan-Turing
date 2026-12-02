//Escribe un programa que muestre tu horario de clase correctamente tabulado.
//Modificalo añadiendo colores para cada asignatura.

public class Ejercicio05 {

    /*Constantes de cada color y de fila para no tener que escribir todo el rato el codigo 
    y es más facil escribir solo "Rojo" en comparacion con "\033[31m" */

    public static final String FILA = "%-7s%-10s%-10s%-10s%-10s%-10s\n";
    public static final String RESET = "\033[0m"; 
    public static final String GRIS = "\033[30m";
    public static final String ROJO = "\033[31m";
    public static final String VERDE = "\033[32m";
    public static final String AMARILLO = "\033[33m";
    public static final String AZUL = "\033[34m";
    public static final String MAGENTA = "\033[35m";
    public static final String CYAN = "\033[36m";
    public static final String BLANCO = "\033[37m";

    public static void main(String[] args){

        System.out.println("\n================= Horario de 1.º DAM =================\n");
        System.out.printf(FILA, "Hora", "Lunes", "Martes", "Miércoles", "Jueves", "Viernes");

        /* Como cada una tendrá un espacio distinto no declaro un constante ESPACIO 
        pero podria haber usado formato con los %-...s */
        
        System.out.printf(FILA, "8:15", 
                GRIS + "Sost" + RESET + "      " , 
                ROJO + "IPE" + RESET + "       ", 
                VERDE +"BD" + RESET + "        ", 
                ROJO + "IPE" + RESET + "       ", 
                AMARILLO + "Prog" + RESET);

        System.out.printf(FILA, "9:15",
                AZUL + "Dig" + RESET + "       ",
                ROJO + "IPE" + RESET + "       ",
                VERDE + "BD" + RESET + "        ",
                MAGENTA + "LMSGI" + RESET + "     ",
                AMARILLO + "Prog" + RESET);

        System.out.printf(FILA, "10:15",
                AMARILLO + "Prog" + RESET + "      ",
                AMARILLO + "Prog" + RESET + "      ", 
                CYAN + "Sist" + RESET + "      ",
                VERDE + "BD" + RESET + "        ",
                CYAN + "Sist" + RESET);

        System.out.printf(FILA, "11:15", "Recreo", "Recreo", "Recreo", "Recreo", "Recreo");

        System.out.printf(FILA, "12:45",
                AMARILLO + "Prog" + RESET + "      ",
                AMARILLO + "Prog" + RESET + "      ",
                BLANCO + "EntDes" + RESET + "    ",
                VERDE + "BD" + RESET + "        ",
                CYAN + "Sist" + RESET);

        System.out.printf(FILA, "13:45",
                VERDE + "BD" + RESET + "        ", 
                CYAN + "Sist" + RESET + "      ",
                BLANCO + "EntDes" + RESET + "    ",
                AMARILLO + "Prog" + RESET + "      ",
                MAGENTA + "LMSGI" + RESET);

        System.out.printf(FILA, "14:45",
                VERDE + "BD" + RESET + "        ",
                CYAN + "Sist" + RESET + "      ",
                BLANCO + "EntDes" + RESET + "    ",
                AMARILLO + "Prog" + RESET + "      ",
                MAGENTA + "LMSGI" + RESET);

    }

}