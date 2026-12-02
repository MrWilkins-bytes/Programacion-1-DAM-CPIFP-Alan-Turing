import java.util.Scanner;

public class Ejercicio01 {

    public static void main(String[] args) {
    
        // Declaramos los variables que vamos a usar en el ejercicio.
        int primerNumero;
        int segundoNumero;
        Scanner teclado = new Scanner(System.in);

        // Mostramos el título.
        System.out.println("Este programa multiplica dos números enteros.");

        // Pedimos los datos al usuario.
        System.out.print("Por favor, introduzca el primer número: ");
        primerNumero = teclado.nextInt();
        System.out.print("Introduzca el segundo número: ");
        segundoNumero = teclado.nextInt();

        // Mostramos el resultado.
        System.out.printf("%d * %d = %d\n", primerNumero, segundoNumero, primerNumero * segundoNumero);
    teclado.close();
    }
}