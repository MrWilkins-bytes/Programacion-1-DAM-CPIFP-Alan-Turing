import java.util.Scanner;

import clases.Pocion;
/**
 * Laboratorio de ALCHEMIA
 * ESCRIBE AQUÍ TU NOMBRE Y APELLIDOS
 */
public class Main {

    public static void main(String[] args) {
        int cantidad = 0 ;
        int elegirPocion = 0 ; 
        int opcion ;
        Scanner entrada = new Scanner(System.in) ;
        Pocion curacion = new Pocion("Curación", 14, 4) ;
        Pocion elixir = new Pocion("Elixir Caótico", 10, 5 ) ;
        do {
            menu() ;
            System.out.print("Elige una opción: ") ;
            opcion = entrada.nextInt() ;

            switch (opcion) {
                case 0:
                    break ;
                case 1:
                    mostrarPociones() ;
                    elegirPocion = entrada.nextInt() ;
                    switch (elegirPocion) {
                    case 1:
                        System.out.printf("Cantidad de ingredientes: %d" /**, Importar cantidad de poción de curación*/) ;
                        break ;
                    case 2:
                        System.out.printf("Cantidad de ingredientes: %d" /**, Importar cantidad de poción de elixir*/);
                        break ;
                    }
                    break ;
                case 2:
                    System.out.println("=== FABRICAR UNA DOSIS ===") ;
                    System.out.println("\n1. Curación") ;
                    System.out.println("2. Elixir caótico\n") ;
                    System.out.print("\nSelecciona una poción: ") ;
                    if (elegirPocion == 1) {
                        if (ingredientesSuficientes == true) {
                            curacion.fabricar() ;
                            System.out.println("Dosis fabricada correctamente.") ;
                            System.out.printf("Ingredientes restantes: %d"/**, Importar cantidad de poción de curación*/) ;
                        }  else {
                            System.out.println("No hay suficientes ingredientes.") ;
                        } 
                    } else if (elegirPocion == 2) {
                        if (ingredientesSuficientes == true) {
                        elixir.fabricar() ;
                            System.out.println("Dosis fabricada correctamente.") ;
                            System.out.printf("Ingredientes restantes: %d"/**, Importar cantidad de poción de curación*/) ;
                        }  else {
                        System.out.println("No hay suficientes ingredientes.") ;
                    } else {
                        System.out.println("No has elegido una poción para fabricar.");
                    }
                    break ;
                case 3:
                    System.out.println("=== FABRICAR UN LOTE ===") ;
                    System.out.println("\n1. Curación") ;
                    System.out.println("2. Elixir caótico\n") ;
                    System.out.print("\nSelecciona una poción: ") ;
                    elegirPocion = entrada.nextInt() ;
                    System.out.print("\nNúmero de dosis: ") ; 
                    break ;
                case 4:
                    if (elegirPocion == 1) {
                        System.out.print("Introduce la cantidad de ingredientes que desea: ") ;
                        cantidad = entrada.nextInt() ;
                        curacion.reponer(cantidad) ; 
                    } else {
                        System.out.print("Introduce la cantidad de ingredientes que desea; ") ;
                        cantidad = entrada.nextInt() ;
                        elixir.reponer(cantidad) ;
                    }   
                    break ;
                case 5:
                    break ;
                default:
                    System.out.println("ERROR*: Elige una opción válida") ;
                    break;
            }  
        } while (opcion != 0) ;

    }
    /**
     * Muestra el menú de la aplicación en pantalla
     */
    public static void menu() {
        System.out.println("╔══════════════════════════════════╗") ;
        System.out.println("║       LABORATORIO ALCHEMIA       ║") ;
        System.out.println("╠══════════════════════════════════╣") ;
        System.out.println("║ 1. Mostrar pociones              ║") ;
        System.out.println("║ 2. Fabricar una dosis            ║") ;
        System.out.println("║ 3. Fabricar un lote              ║") ;
        System.out.println("║ 4. Reponer ingredientes          ║") ;
        System.out.println("║ 5. Mostrar estadísticas          ║") ;
        System.out.println("║ 0. Salir                         ║") ;
        System.out.println("╚══════════════════════════════════╝") ;
        System.out.println();
    }

    /**
     * Muestra las pociones disponibles en el laboratorio
     */
    public static void mostrarPociones() {
        System.out.println("1. Curación");
        System.out.println("2. Elixir caótico");
        System.out.println();
        System.out.print("Selecciona una poción: ") ;
    }
}