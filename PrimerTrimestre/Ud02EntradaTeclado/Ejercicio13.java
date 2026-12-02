import java.util.Scanner;
public class Ejercicio13 {
   
    // Creamos constantes para ahorarnos trabajo por si tenemos que cambiar algo 
    // y para dejar el código más limpio.
    public static final String TITULO = "Conversos de tiempo";
    public static final String SEPARADOR = "-------------------";
    public static final int SEGUNDOS_POR_HORA = 3600;
    public static final int SEGUNDOS_POR_MINUTO = 60;

    public static void main(String[] args) {

        // Declaramos variables que vayamos a usar en el ejercicio
        int segundos;
        int minutos;
        int horas;
        int resto;
        Scanner teclado = new Scanner(System.in);

        // Mostramos el Titulo con su separador.
        System.out.printf("%s\n%s\n",TITULO, SEPARADOR);

        // Pedimos al usuario la cantidad de segundos
        System.out.print("Introduzca una cantidad de segundos: ");
        segundos = teclado.nextInt();

        // Calculo para conseguir los segundos en total distribuido en horas, minutos, y segundos restantes.
        horas = segundos / SEGUNDOS_POR_HORA;
        minutos = (segundos % SEGUNDOS_POR_HORA) / SEGUNDOS_POR_MINUTO;
        resto = (segundos % SEGUNDOS_POR_HORA) % SEGUNDOS_POR_MINUTO;
        
        // Mostramos el resultado del ejercicio.
        System.out.printf("%d segundos son %d horas, %d minutos y %d segundos", segundos, horas, minutos, resto);
        teclado.close();
    }

}
