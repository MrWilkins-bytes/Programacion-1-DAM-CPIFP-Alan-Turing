import java.util.Scanner;

public class Ejercicio12 {
    
    public static void main(String[] args) {
        
        int numero;
        String paridad;
        String divisibilidad;
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce un número entero: ");
        numero = teclado.nextInt();

        if (numero % 2 == 0) {
            paridad = "par";
        } else {
            paridad = "impar";
        }

        if (numero % 5 == 0) {
            divisibilidad = "divisible";
        } else {
            divisibilidad = "no es divisible";
        }

        System.out.printf("El número introducido es %s y %s entre 5.\n", paridad, divisibilidad);
        teclado.close();
    }

}
