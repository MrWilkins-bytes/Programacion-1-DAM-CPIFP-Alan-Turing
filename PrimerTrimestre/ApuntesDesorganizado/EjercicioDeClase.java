import java.util.Scanner;

public class EjercicioDeClase {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in) ;
        int num ;
        
        System.out.print("Introduce un número entre el 1 y 100: ") ;
        num = entrada.nextInt() ;

        if ((num >= 1) && (num <= 100)) {
            System.out.printf ("¡Enhorabuena! el número esta en el rango.") ;
        } else {
            System.out.printf ("Te he dicho un valor entre 0 y 100.") ;
        }

        System.out.printf((num >= 1) && (num <= 100)?"Enhorabuena el numero esta en el rango.":"Te he dicho un valor entre 0 y 100.") ; 

        entrada.close() ;
    }

}