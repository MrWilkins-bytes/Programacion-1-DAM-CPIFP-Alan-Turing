package EjercicioClase;

import java.util.Scanner;

import EjercicioClase.clases.Guerrero;
import EjercicioClase.clases.Juego;
import EjercicioClase.clases.Ninja;

public class Main {
    
    public static void main(String[] args) {
        
        Juego juego;
        int opcion ;
        String nombre ;

        Scanner entrada = new Scanner(System.in) ;

        do {
            System.out.println("==== OCARINA OF THE REMASTERED ====") ;
            System.out.println("1. Guerrero") ;
            System.out.println("2. Ninja") ;
            System.out.println("0. Salir") ;
        
            System.out.println("Selecciona el personaje con el que quieras jugar: ") ;
            opcion = entrada.nextInt() ;

            switch (opcion) {
                case 1:
                    nombre = leerNombre(entrada) ;
                    juego = new Juego(new Guerrero(nombre) ) ;
                    juego.jugar() ;
                    break;
                case 2: 
                    nombre = leerNombre(entrada) ;
                    juego = new Juego(new Ninja(nombre) ) ;
                    juego.jugar() ;
                    break ;
                default:
                    System.out.println("**ERROR: el tipo de personaje no existe.") ;
                    break;
            }

        } while (opcion != 0) ;

        entrada.close() ;

    }

    private static String leerNombre(Scanner entrada) {
        String nombre ;
        
        System.out.print("Nombre del personaje: ") ;
        nombre = entrada.next() ;
        return nombre ;
    }

}
