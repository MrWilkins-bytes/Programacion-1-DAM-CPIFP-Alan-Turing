import java.util.Scanner;
public class Ejercicio02 {
   
    // Declaramos el constante para que la lectura sea más fácil y limpia, no es lo mismo ver horas * 12 a ver horas * EUROS_POR_SEMANA
    // gracias a la constante entendemos mejor el código.
    public static final int EUROS_POR_SEMANA = 12;

    public static void main(String[] args) {
        
        // Declaramos variable horas para el ejercicio.
        int horas;
        Scanner teclado = new Scanner(System.in);

        // Pedimos al usuario la cantidad de horas.
        System.out.print("Introduzca el número de horas trabajadas durante la semana: ");
        horas = teclado.nextInt();

        // Mostramos el resultado del calculo.
        System.out.printf("Su salario semanal es de %d euros.\n", horas * EUROS_POR_SEMANA);
        teclado.close();
    }

}
