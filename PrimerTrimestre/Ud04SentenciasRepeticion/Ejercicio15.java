import java.util.Scanner;

public class Ejercicio15 {
    
    public static final int INCREMENTO = 7;

    public static void main(String[] args) {
        
        int numero;
        int primerNumero;
        int segundoNumero;
        int menorNumero;
        int mayorNumero;
        boolean primeroDeLaSerie;
        Scanner teclado = new Scanner(System.in);

        do {
            System.out.print("Introduzca un número entero: ");
            primerNumero = teclado.nextInt();
            System.out.print("Introduzca otro número distinto al anterior: ");
            segundoNumero = teclado.nextInt();        
        } while (primerNumero == segundoNumero); 
        
        if (primerNumero < segundoNumero) {
            menorNumero = primerNumero;
            mayorNumero = segundoNumero;
        } else {
            menorNumero = segundoNumero;
            mayorNumero = primerNumero;
        }

        numero = menorNumero;
        primeroDeLaSerie = true;

        while (numero <= mayorNumero) {
            if (!primeroDeLaSerie) {
                System.out.print(" ");
            }

            System.out.print(numero);
            primeroDeLaSerie = false;
            numero += INCREMENTO;
        }

        teclado.close();

    }

}
