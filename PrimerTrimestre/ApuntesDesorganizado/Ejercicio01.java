import java.util.Scanner;
public class Ejercicio01 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in) ;
        int edad ;

        System.out.print("Introduce su edad porfavor: ") ;
        edad = entrada.nextInt() ;

        if (edad > 0 && edad < 18) {
            System.out.println("Eres menor de edad");
        } 
        else if (edad >= 18 && edad < 67) {
            System.out.println("Eres mayor de edad");
        } 
        else if (edad >= 67) {
            System.out.println("Estás jubilado");
        } 
        else {
            System.out.println("**ERROR repítelo");
        }
        entrada.close() ;
    }

}