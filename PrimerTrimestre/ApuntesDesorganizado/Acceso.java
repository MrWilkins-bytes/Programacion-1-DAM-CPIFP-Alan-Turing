public class Acceso {

    public static String CODIGO = 1234 ;

    public static void main(String[] args) {

        String cadena ;

        System.out.print("Introduzca el código: ") ;
        cadena = System.console().readLine() ;

        if (cadena.equals(CODIGO)) {
            System.out.println("Acceso permitido.") ;
        } else {
            System.out.println("Acceso NO PERMITIDO") ;
        }
    }

}