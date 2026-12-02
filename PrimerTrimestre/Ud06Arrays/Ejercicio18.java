import java.util.Scanner ;
public class Ejercicio18 {
    
    public static final int N = 12 ;

    public static void main(String[] args) {
        
        int [] numero = new int[N] ;
        Scanner entrada = new Scanner(System.in) ;
        int insertar ;
        int posicion ;

        System.out.println("Array Original:") ;
        for (int i = 0 ; i < numero.length ; i++ ) { 
            System.out.printf("%d ", i) ;
        }

        System.out.println() ;

        for (int i = 0 ; i < numero.length ; i++ ) {
            numero[i] = (int) (Math.random() * 201) ;
            System.out.printf("%d ", numero[i]) ;
        }

        System.out.print("\nIntroduzca el número que quiere insertar: ") ;
        insertar = entrada.nextInt() ;
        System.out.print("Introduzca la posición donde lo quiere insertar (0-11): ") ;
        posicion = entrada.nextInt() ;


    entrada.close() ;
    }
}

