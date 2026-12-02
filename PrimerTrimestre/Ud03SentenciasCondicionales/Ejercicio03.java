import java.util.Scanner;
public class Ejercicio03 {

    public static final int HORAS_ORDINARIAS = 40;
    public static final int EUROS_HORA_ORDINARIA= 12;
    public static final int EUROS_HORA_EXTRA = 16;

    public static void main(String[] args) {
        
        int horas;
        int sueldo;
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduzca el número de horas trabajadas durante la semana: ");
        horas = teclado.nextInt();

        if (horas < 0) {
            System.out.println("El número de horas no es correcta.");
        } else {
            if (horas <= HORAS_ORDINARIAS) {
                sueldo = horas * EUROS_HORA_ORDINARIA;
            } else {
                sueldo = HORAS_ORDINARIAS * EUROS_HORA_ORDINARIA +  (horas - HORAS_ORDINARIAS) * EUROS_HORA_EXTRA;
            }
            System.out.printf("El sueldo semanal que le corresponde es de %d euros.\n", sueldo);
        }
        teclado.close();
    }

}
