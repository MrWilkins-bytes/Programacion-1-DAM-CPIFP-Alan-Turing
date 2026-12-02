public class Entrada {

    public static void main(String[] args) {

        String linea ;
        String nombre ;
        int edad ;
        float estatura ;

        System.out.print("Dime cómo te llmas: ") ;
        nombre = System.console().readLine() ;

        System.out.printf("Hola, %s, ¡Encantado de conocerte!", nombre) ;

        // Solicitamos la edad del usuario
        System.out.print("¿Qué edad tienes?") ;
        

        //leemos desde teclado una cadena
        linea = System.console().readLine() ;

        // Convertimos la cadena en un valor de tipo entero
        edad = Integer.parseInt(linea) ;

        // Mostramos qué edad tendrá dentro de 10 años
        System.out.printf("Dentro de 10 años tendras %d anios. \n", edad + 10) ;

        // Solicitamos la altura 
        System.out.print("Estatura (metros): ") ;
        estatura = Float.parseFloat ( System.console().readLine() ) ;

        System.out.printf("Mides %.f metros \n", estatura) ;


    }
}