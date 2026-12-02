// Igual que el programa anterior, pero esta vez la pirámide estará hueca (se debe ver únicamente el
//contorno hecho con asteriscos).

public class Ejercicio07 {

    public static void main(String[] args) {


        /*
        --> Usando solo espacios
        System.out.println("    *") ;
        System.out.println("   * *") ;
        System.out.println("  *   *") ;
        System.out.println(" *     *") ; 
        System.out.println("*********") ;

        --> Usando un string y controlandolo con caracteres (espacios).
        System.out.printf("%5s%n", "*") ;
        System.out.printf("%6s%n", "* *") ;
        System.out.printf("%7s%n", "*   *") ;
        System.out.printf("%8s%n", "*     *") ;
        System.out.printf("%9s%n", "*********") ;
        */

        //Otra forma de hacerlo usando dos strings y controlandolo con caracteres.
        System.out.printf("%5s%n", "*") ;
        System.out.printf("%4s%2s%n", "*","*") ;
        System.out.printf("%3s%4s%n", "*","*") ;
        System.out.printf("%2s%6s%n", "*","*") ;
        System.out.printf("%9s%n", "*********") ;


    }
}