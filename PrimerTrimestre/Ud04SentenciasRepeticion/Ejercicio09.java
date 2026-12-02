import java.util.Scanner;

public class Ejercicio09 {
    
    public static void main(String[] args) {
        
        int numero;
        int i;
        int anterior;
        int siguiente;
        int actual;
        Scanner teclado = new Scanner(System.in);

        System.out.println("\033[1mN PRIMERO NÚMEROS DE LA SERIE DE FIBONACCI\033[0m");
        System.out.print("Introduce un número: ");
        numero = teclado.nextInt();

        anterior = 0;
        actual = 1;

        for(i = 0; i <= numero; i++) {
            System.out.print(anterior + " "); 
            siguiente = anterior + actual;  
            anterior = actual;
            actual = siguiente;            
        }
        System.out.println();
        teclado.close();

    }

}
