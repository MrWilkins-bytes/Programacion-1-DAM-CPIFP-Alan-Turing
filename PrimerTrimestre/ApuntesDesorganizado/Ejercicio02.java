import java.util.Scanner ;
public class Ejercicio02{

    public static void main(String[] args){

        int mes ;
        
        System.out.print("Introduce el número del mes: ") ;
        mes = Integer.parseInt( System.console().readLine() ) ;

        switch(mes) {

            case 1 : 
            System.out.println("El mes es enero.") ;
            break ;
            case 2 :
            System.out.println("El mes es febrero.") ;
            break ;    
            case 3 :
            System.out.println("El mes es marzo.") ;
            break ;    
            case 4 :
            System.out.println("El mes es abril.") ;
            break ;    
            case 5 :
            System.out.println("El mes es mayo.") ;
            break ;
            case 6 :
            System.out.println("El mes es junio.") ;
            break ;
            case 7 :
            System.out.println("El mes es julio.") ;
            break ;
            case 8 :
            System.out.println("El mes es agosto.") ;
            break ;
            case 9 :
            System.out.println("El mes es septiembre.") ;
            break ;
            case 10 :
            System.out.println("El mes es octubre.") ;
            break ;
            case 11 :
            System.out.println("El mes es noviembre.") ;
            break ;
            case 12 :
            System.out.println("El mes es diciembre.") ;
            break ;
        }

    }

}