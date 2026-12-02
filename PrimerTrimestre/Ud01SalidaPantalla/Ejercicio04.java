//Escribe un programa que muestre tu horario de clase correctamente tabulado / alineado.

public class Ejercicio04 {

    public static final String FILA = "%-7s%-10s%-10s%-10s%-10s%-10s\n";

    public static void main(String[] args){

        /*Espacios
        System.out.println("Lunes   Martes    Miércoles    Jueves    Viernes");
        System.out.println("Sost     IPE         BD          IPE      Prog");
        System.out.println("Digi     IPE         BD         LMSGI     Prog");
        System.out.println("Prog    Prog        Sist         BD       Sist");
        System.out.println("Prog    Prog       EntDes        BD       Sist");
        System.out.println(" BD     Sist       EntDes       Prog      LMSGI");
        System.out.println(" BD     Sist       EntDes       Prog      LMSGI\n");  
        
        Tabulación
        System.out.println("Lunes\tMartes\tMiércoles\tJueves\tViernes");
        System.out.println("Sost\tIPE\tBD\t\tIPE\tProg");
        System.out.println("Digi\tIPE\tBD\t\tLMSGI\tProg");
        System.out.println("Prog\tProg\tSist\t\tBD\tSist");
        System.out.println("Prog\tProg\tEntDes\t\tBD\tSist");
        System.out.println("BD\tSist\tEntDes\t\tProg\tLMSGI");
        System.out.println("BD\tSist\tEntDes\t\tProg\tLMSGI");
        */
        
        /* Mejor estructura en comparación con las otras y además con la constante FILA
        podemos tener todas con el mismo formato y nos ahorramos tener que meterlo para cada fila
        escribiendo el codigo o editandolo*/

        System.out.println("\n================= Horario de 1.º DAM =================\n");
        System.out.printf(FILA, "Hora", "Lunes", "Martes", "Miércoles", "Jueves", "Viernes");
        System.out.printf(FILA, "8:15", "Sost", "IPE", "BD", "IPE", "Prog");
        System.out.printf(FILA, "9:15", "Dig", "IPE", "BD", "LMSGI", "Prog");
        System.out.printf(FILA, "10:15", "Prog", "Prog", "Sist", "BD", "Sist");
        System.out.printf(FILA, "11:15", "Recreo", "Recreo", "Recreo", "Recreo", "Recreo");
        System.out.printf(FILA, "12:45", "Prog", "Prog", "EntDes", "BD", "Sist");
        System.out.printf(FILA, "13:45", "BD", "Sist", "EntDes", "Prog", "LMSGI");
        System.out.printf(FILA, "14:45", "BD", "Sust", "EntDes", "Prog", "LMSGI");

    }

}