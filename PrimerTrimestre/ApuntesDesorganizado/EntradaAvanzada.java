import java.util.Locale;
import java.util.Scanner;

public class EntradaAvanzada {

    public static void main(String[] args) {

        int edad ;
        float estatura ;
        String nombre ;
        Scanner entrada ;
        String linea ;
        String direccion ;
        String Apellido ;

        // Creamos el objeto de clase Scanner
        entrada = new Scanner (System.in).useLocale(Locale.ENGLISH) ;

        // Indicamos a Scanner que queremos usar el punto como separador decimal
        //entrada.useLocale(Locale.ENGLISH) ;

        // Pedimos información al usuario
        System.out.print("Dime tu nombre y Apellido: ") ;
        nombre = entrada.next() ;
        // En el caso que no estuvieramos usando next() sería así: porque así pregunta
        // nombre primero y despues apellido, pero si usamos next() primero pregunta nombre 
        // y apellido juntos.
        // System.out.print( "Y ahora tu apellido: ") ;
        Apellido = entrada.nextLine().toUpperCase() ;

        // Pedimos información al usuario
        System.out.printf("Hola, %s %s, ¡Encantado de conocerte!\n", nombre, Apellido) ;

        // Solicitamos la edad
        System.out.print("Cual es tu edad? ") ;
        edad = entrada.nextInt() ;
        System.out.printf("Tienes %d anios.\n", edad) ;

        // Solicitamos la estatura
        System.out.print("Estatura (metros): ") ;
        estatura = entrada.nextFloat() ;

        System.out.printf("Mides %.3f metros.\n", estatura) ;

        linea = String.format(Locale.ENGLISH, "Mides %.3f metros.\n", estatura) ;
        System.out.println(linea) ;

        // Limpiamos el buffer de teclado
        entrada.nextLine() ;

        // Solicitamos la dirección
        System.out.print("Dame tu dirección ") ;
        direccion = entrada.nextLine() ;

        System.out.printf("Vives en %s\n", direccion) ;

        // Debemos cerrar el flujo de entrada de datos para liberar recursos del sistema 
        entrada.close() ;

    }
    
}
