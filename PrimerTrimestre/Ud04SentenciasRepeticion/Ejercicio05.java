import java.util.Scanner;

public class Ejercicio05 {
    
    public static final int DESDE = 0;
    public static final int HASTA = 10;

    public static void main(String[] args) {
        
        int numero;
        int i;
        int total;
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce un número y te mostraré su tabla de multiplicar: ");
        numero = teclado.nextInt();

        for(i = DESDE; i <= HASTA; i++) {
            total = numero * i;
            System.out.println(numero + " x " + i + " = " + total);
        }

        teclado.close();
    }

}
