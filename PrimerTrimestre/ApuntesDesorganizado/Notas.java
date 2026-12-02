public class Notas {

    public static void main(String[] args) {

        int nota ;

        System.out.print("Dime tu nombre: ") ;
        nota = Integer.parseInt( System.console().readline() ) ;

        /*
        if (nota <5) {
            System.out.println("Suspenso") ;
        } else {

            if (nota < 7) {
                System.out.println("Aprobado") ;
            } else {
            
                if (nota < 9) {
                    System.out.println("Notable") ;
                } else {
                    System.out.println("Sobresaliente") ;                
                }
            }
        } */

        if (nota <5) {
            System.out.println("Suspenso") ;
        } else if (nota < 7) {
            System.out.println("Aprobado") ;
        } else if (nota <9){
            System.out.println("Notable") ;
        } else {
            System.out.println("Sobresaliente") ;                
        }
    }
}


    
