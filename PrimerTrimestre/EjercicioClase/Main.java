import java.util.Scanner;

import clases.Robot;

public class Main {

    private static final String BORRAR = "\033[H\033[2J" ; 

    public static void main(String[] args) {
        
        int opcion ;

        Robot walle = new Robot("R001", "Wall-e", 70) ;
        Robot eva = new Robot("R002", "EVA", 60) ;

        Scanner entrada = new Scanner(System.in) ;

        System.out.println(BORRAR) ;
        System.out.flush() ;

        do {
        

        System.out.println("===========ESTACIÓN ORIÓN===========") ;
        System.out.println("1. Mostrar información de los robots") ;
        System.out.println("2. Limpiar zonas") ;
        System.out.println("3. Recargar batería") ;
        System.out.println("4. Mostrar batería") ;
        System.out.println("5. Comparar robots") ;
        System.out.println("6. Cambiar identificador") ;
        System.out.println("0. Salir") ;
        System.out.println("====================================") ;
        System.out.printf("Selecciones una opción: ") ;

        opcion = entrada.nextInt() ;

        switch (opcion) {
            case 0 : break ;
            case 1 : 
                System.out.println("REGISTRO ROBOT 1: " + walle) ;
                System.out.println("REGISTRO ROBOT 2: " + eva) ;
                break ;
            case 3: break ;

            case 4 : 
                System.out.println("ESTADO DE LAS BATERÍAS") ;
                walle.estadoBateria() ;
                eva.estadoBateria();
                break;
            case 5: break ;
            case 6: break ;


            default:
                System.out.println("**ERROR: opción incorrecta.") ;
                break;
        }

        } while (opcion != 0) ;

        entrada.close();
    }
}
