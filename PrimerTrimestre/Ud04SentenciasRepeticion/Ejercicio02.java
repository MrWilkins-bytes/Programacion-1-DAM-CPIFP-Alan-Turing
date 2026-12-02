public class Ejercicio02 {
    
    public static final int INICIO = 0 ;
    public static final int FIN = 100 ;
    public static final int PASO = 5 ;
    
    public static void main(String[] args) {

    int numero = 0 ;

    while (numero <= FIN) {
        System.out.print(numero) ;
        numero += PASO ;

        if (numero <= FIN) {
            System.out.print(" ") ;
        }
    }
    System.out.println();

    }

}
