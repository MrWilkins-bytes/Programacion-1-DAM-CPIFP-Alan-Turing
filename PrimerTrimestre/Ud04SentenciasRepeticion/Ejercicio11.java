import java.util.Scanner;

public class Ejercicio11 {
    
    public static void main(String[] args) {
        
        int base;
        int exponente;
        int potencia;
        int i;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Cálculo de una potencia");
        System.out.print("Introduzca la base: ");
        base = teclado.nextInt();
        System.out.print("Introduzca el exponente: ");
        exponente = teclado.nextInt();

        potencia = 1;

        for(i = 1; i <= exponente; i++) {
            potencia *= base;
        }

        System.out.println(base + "^" + exponente + " = " + potencia);

        teclado.close();
    }

}
