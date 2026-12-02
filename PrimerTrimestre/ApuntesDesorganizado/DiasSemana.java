import java.util.Scanner ;

public class DiasSemana {

    public static void main(String[] args){

        Scanner entrada = new Scanner(System.in) ;
        int dia ;

        System.out.print("Dime el día de la semana (1-7)") ;
        dia = entrada.nextInt() ;
    /*
        if (dia == 1) {
            System.out.println("El día es lunes") ;
        } else if (dia == 2) {
            System.out.println("El día es martes") ;
        } else if (dia == 3) {
            System.out.println("El día es miércoles") ;
        } else if (dia == 4) {
            System.out.println("El día es jueves") ;
        } else if (dia == 5) {
            System.out.println("El día es viernes") ;
        } else if (dia == 6) {
            System.out.println("El día es sábado") ;
        } else if (dia == 7) {
            System.out.println("El día es domingo") ;
        } else {
            System.out.println("**ERROR: debes introducir un valor entre 1 y 7") ;
        }
    */
    /*
        switch (dia) {
            case 1:
                System.out.println("El día es lunes") ;
                break;
            case 2:
                System.out.println("El día es miércoles") ;
                break;
            case 3:
                System.out.println("El día es miércoles") ;
                break;
            case 4:
                System.out.println("El día es jueves") ;
                break;
            case 5:
                System.out.println("El día es viernes") ;
                break;
            case 6:    
                System.out.println("El día es sábado") ;
                break;
            case 7:
                System.out.println("El día es domingo") ;
                break;
            default:
                System.out.println("**ERROR: debes introducir un valor entre 1 y 7") ;    
        }
    */
        entrada.close() ;
    }
}