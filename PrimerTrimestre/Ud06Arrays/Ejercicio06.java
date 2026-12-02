import java.util.Scanner ;
public class Ejercicio06 {


    public static void main(String[] args) {
    
    int [] numeros = new int [8] ;
    Scanner entrada = new Scanner(System.in) ;

    System.out.println("Introduzca 8 números enteros, pulse INTRO después de cada número: ") ;
    for (int i = 0 ; i < numeros.length ; i++) {
        numeros[i] = entrada.nextInt() ;
    }
    for (int i = 0;  i < numeros.length ; i++ ) {
        System.out.printf("%d %s\n", numeros[i], numeros[i] % 2 == 0 ? "par" : "impar") ;
    }
    entrada.close() ;
    }
}