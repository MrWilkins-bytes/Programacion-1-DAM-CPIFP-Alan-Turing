import java.util.Scanner ;
public class Ejercicio01 {

    public static void main(String[] args) {

        String dia ;
        String diaUPPER ;
        Scanner entrada = new Scanner(System.in) ;
        System.out.print("Introduce un dia de la semana y te diré que asignatura toca a primera hora de ese día: \n") ;
        dia = entrada.nextLine() ;

        diaUPPER = dia.toUpperCase();

        switch  (diaUPPER) {
            case "LUNES" :
                System.out.print("\033[1mSOSTENIBILIDAD\033[0m") ;
                break;
            case "MARTES" :
                System.out.print("\033[1mIPE\033[0m") ;
                break;
            case "MIERCOLES" :
            case "MIÉRCOLES" :
                System.out.print("\033[1mBASE DE DATOS\033[0m") ;
                break;
            case "JUEVES" :
                System.out.print("\033[1mIPE\033[0m") ;
                break;
            case "VIERNES" :
                System.out.print("\033[1mPROGRAMACION\033[0m") ;
                break;
            case "SABADO":
            case "SÁBADO":
            case "DOMINGO":
            default :
               System.out.println("El dia introducido no es correcto");
        }
        entrada.close();
    }
}