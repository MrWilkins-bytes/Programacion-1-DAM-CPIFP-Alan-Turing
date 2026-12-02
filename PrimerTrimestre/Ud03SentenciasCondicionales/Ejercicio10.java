import java.util.Scanner;

public class Ejercicio10 {
    
    public static final int HORA_MINIMA = 0;
    public static final int MINUTO_MINIMO = 0;
    public static final int HORAS_POR_DIA = 24;
    public static final int MINUTOS_POR_HORA = 60;
    public static final int SEGUNDOS_POR_MINUTO = 60; 

    public static void main(String[] args) {
        
        int hora;
        int minutos;
        int segundosHastaMedianoche;
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce la hora: ");
        hora = teclado.nextInt();
        System.out.print("Introduce los minutos: ");
        minutos = teclado.nextInt();

        if (hora > HORAS_POR_DIA || hora < HORA_MINIMA || minutos > MINUTOS_POR_HORA || minutos < MINUTO_MINIMO) {
            System.out.println("La hora introducida no es correcta.");
        } else {
            segundosHastaMedianoche = (HORAS_POR_DIA * MINUTOS_POR_HORA - (hora * MINUTOS_POR_HORA + minutos)) * SEGUNDOS_POR_MINUTO;
            System.out.printf("Desde las %02d:%02d hasta la medianoche faltan %d segundos.\n", hora, minutos, segundosHastaMedianoche);
        }
        teclado.close();
    }

}
