import java.util.Scanner ;
public class Ejercicio11 {
 
    public static void main(String[] args) {
        
        int [] numero = new int[100] ;
        Scanner entrada = new Scanner(System.in) ;
        int cambiar ;
        int cambiado ;

        for (int i = 0 ; i < 100 ; i++ ) {
            numero[i] = (int) (Math.random() * 21);
            System.out.printf("%d ", numero[i]) ;
        }

        System.out.print("\nIntroduzca un número de los que se han mostrado: ") ;
        cambiar = entrada.nextInt() ;
        System.out.print("Introduzca el valor por el que quiere sustituirlo: ") ;
        cambiado = entrada.nextInt() ;

        for (int i = 0 ; i< numero.length ; i++) {
            if (numero[i] == cambiar ) {
            numero [i] = cambiado ;
                System.out.printf("\"%d\" ", numero[i] ) ;
            } else {
                System.out.printf("%d ", numero[i] ) ;
            }
        }
    entrada.close() ;
    }

}
