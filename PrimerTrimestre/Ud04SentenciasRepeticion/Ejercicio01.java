public class Ejercicio01 {
    
    public static final int INICIO = 0 ;
    public static final int FIN = 100 ;
    public static final int PASO = 5 ; 


    public static void main(String[] args) {
        
        int numero ;

        for (numero = INICIO; numero <= FIN; numero += PASO) {
            System.out.print(numero) ;

            if (numero < FIN) {
                System.out.print(" ") ; 
            }
        }

        System.out.println() ;

    }

}
