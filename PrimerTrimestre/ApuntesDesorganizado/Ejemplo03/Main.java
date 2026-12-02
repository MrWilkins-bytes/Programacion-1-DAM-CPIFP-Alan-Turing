import java.util.Scanner;

import clases.MaquinaTragaperras;

public class Main {
    

    public static void main(String[] args) {
        
        int saldo;
        int opcion ;
        char seleccion = 'S' ; 
        MaquinaTragaperras tragaperras ;
        Scanner entrada = new Scanner(System.in) ;

        // Podemos inicializar/instanciar la máquina tragaperras
        tragaperras = new MaquinaTragaperras(0) ;

        do {
            System.out.println("===== TRAGAPERRAS ALAN TURING =====") ;
            System.out.println("1. Empezar a jugar") ;
            System.out.println("2. Meter Saldo") ;
            System.out.println("3. Sacar saldo") ;
            System.out.println("0. Salir") ;
            System.out.println("\nOpción: ") ;

            opcion = entrada.nextInt() ;

            switch(opcion) {

                case 0 : break ;
                case 1 : 
                    while ( tragaperras.tieneSaldoSuficiente() && (seleccion == 'S')){
                
                    tragaperras.jugar() ;

                    System.out.printf("Saldo: %d\n", tragaperras.getSaldo()) ; 

                    System.out.printf("¿Quieres tirar de nuevo? (S|N): ") ;
                    seleccion = entrada.next().toUpperCase().charAt(0) ;
                } break ;
                // METER SALDO
                case 2 :
                    System.out.print("Introduce el saldo: ") ;
                    saldo = entrada.nextInt() ;
                    tragaperras.incrementarSaldo(saldo);
                    break ;
                case 3 : break ;
                default : 
                    System.out.println("**ERROR: opción incorrecta.\n") ;
            }

        } while (opcion != 0) ;

        entrada.close() ;
    }
}
