import java.util.Scanner;

public class Ejercicio12 {
    
    public static void main(String[] args) {

        int base;
        int exponenteMaximo;
        int exponente;
        int potencia;
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduzca la base: ");
        base = teclado.nextInt();
        System.out.print("Introduzca el exponente máximo: ");
        exponenteMaximo = teclado.nextInt();  

        potencia = 1;

        for (exponente = 0; exponente <= exponenteMaximo; exponente++) {
            System.out.println(base + "^" + exponente + " = " + potencia);
            potencia *= base;
        }
        teclado.close();

    }

}
