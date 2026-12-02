import java.util.Scanner;
public class Ejercicio04 {
    
    public static final double CONVERSOR_PESETAS = 166.386 ;
    
    public static void main(String[] args) {
        
        // Declaramos las variables.
        int pesetas;
        double euros;
        Scanner teclado = new Scanner(System.in);

        // Pedimos al usuario la cantidad de pesetas.
        System.out.print("Introduzca la cantidad de pesetas que quiere covertir: ");
        pesetas = teclado.nextInt();

        // Realizamos el calculo en una variable nueva y mostramos después el resultado. 
        euros = pesetas / CONVERSOR_PESETAS;
        System.out.printf("%d pesetas son %.2f euros.", pesetas, euros );
        teclado.close();
    }
}
