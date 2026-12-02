import java.util.Scanner;

public class Ejercicio08 {
    
    public static void main(String[] args) {
        
        int numero;
        int i;
        int cuadrado;
        int cubo;
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduzca un número: ");
        numero = teclado.nextInt();
        System.out.println();
        System.out.println("  n  |    n2   |    n3");
        System.out.println("---------------------------");

        for(i = 0; i <= 5; i++) {
            cuadrado = numero * numero;
            cubo = cuadrado * numero;
            System.out.printf("  %2d |   %3d   |   %4d\n", numero, cuadrado, cubo);
            numero++;
        }

        teclado.close();
    }

}
