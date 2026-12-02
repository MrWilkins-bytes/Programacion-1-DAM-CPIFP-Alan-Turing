public class Colores{

    public static void main(String[] args) {

        // Colores de la letra
        System.out.println("\033[30mGris\033[0m") ; // [0m Restablecer colores y estilos.
        System.out.println("\033[31mRojo\033[0m") ;
        System.out.println("\033[32mVerde\033[0m") ;
        System.out.println("\033[33mAmarillo\033[0m") ;
        System.out.println("\033[34mAzul\033[0m") ;
        System.out.println("\033[35mMagenta\033[0m") ;
        System.out.println("\033[36mCyan\033[0m") ;
        System.out.println("\033[37mBlanco\033[0m") ;
        
        // Colores del fondo
        System.out.println("\033[40mNegro\033[0m") ;
        System.out.println("\033[41mRojo\033[0m") ;
        System.out.println("\033[42mVerde\033[0m") ;
        System.out.println("\033[43mAmarrillo\033[0m") ;
        System.out.println("\033[44mAzul\033[0m") ;
        System.out.println("\033[45Magenta\033[0m") ;
        System.out.println("\033[46mCyan\033[0m") ;

        // Colores RGB personalizados (tinta)
        System.out.println("\033[38;5;123;86;219mColor Malva\033[0m") ;

        // Colores RGB personalizados (fondo)
        System.out.println("\033[48;2;237;255;90mColor Amarrillo Pollo\033[0m") ;

        // Estilos
        System.out.println("\033[1m- Negrita\033[033") ;
        System.out.println("\033[3m- Itálica\033[033") ;
        System.out.println("\033[4m- Subrayado\033[033") ;

        //Combinación de los tres Estilos
        System.out.println("\033[1m\033[38;2;123;86;219m\033[48;2;237;255;90m- Negrita\033[0m") ;

        //
        System.out.println("") ;

        // Caracteres UNICODE
        System.out.println("¡Hola mundo! \u263A") ;
        System.out.println("Ranita \uD83D\uDC38") ;
        System.out.println("Robot \uD83E\uDD16") ;
        System.out.println("Fantasma \uD83D\uDC7B") ;

        // Impresión con formato
        char comita = '\'' ;
        char caracter = '0' ;
        String cadena = "Sayonara, baby" ;
        int a = 21 ;    // int declara variable entero
        int b = 13 ;
        float c = 14.4f ;  // float delcara variable con decímales pero termina con f.
        int resultado = a * b ; // Calculo de dos variables que se guarda en uno. 
        /* o int resultado ; 
        resultado = a * b ; */

        System.out.printf("\n" + "El numero " + a + " no tiene decimales.") ;
        System.out.printf("\n" + "El resultado de multiplicar " + a + " y " + b + " es " + resultado + "." + "\n") ;
        System.out.printf("El resultado de multiplicar %d y %d es igual a %d.", a, b, resultado) ;
        // Caracteres de escape \n, modificador de formato %d para enteros
        // y \\u se llama escape Unicode o secuencia de escape Unicode.
        System.out.printf("\nEl numero %.2f tiene decimales.\n", c) ;
        // %f Para float y el .2 para mostrar solo dos decimales
        System.out.printf("\nEl articulo tiene un descuento del %.2f %%. \n", c) ; 
        // %% Para mostrar el símbolo del %.
        System.out.printf("Y entonces dijo: \"Sayonara, baby\".\n") ; 
        // \"...\" Para decirle a java que muestre las comillas. 
        System.out.printf("Y entonces dijo: \"%s\" %c\n", cadena, caracter) ;
        // %s para String y %c para char.
        System.out.printf("%8d\n", a) ;
        // %8d = entero ocupando 8 posiciones, alineado a la derecha.
        System.out.printf("%08d\n", b) ;
        // %08d = entero ocupando 8 posiciones, rellenando con ceros.
        System.out.printf("El resultado de multiplicar %2$d y %3$d es igual a %1$d\n", resultado, a, b) ;



        String mensaje = String.format("Precio: %.1f euros", 3.542) ; 
        System.out.print(mensaje) ; // Precio 3.5 euros. --> Para guardar un calculo dentro de un string para después mostrarlo por pantalla.

    }

}