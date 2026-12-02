import java.util.Scanner;

public class Ejercicio11 {
    


    public static void main(String[] args) {
        
        String respuesta;
        int puntos = 0;
        Scanner teclado = new Scanner(System.in);

        System.out.print("\n\033[1mCUESTIONARIO DE 1ºDAM\033[0m");
        System.out.print("\n\033[1m1.\033[0m ¿Cuál de los siguientes tipos de datos tiene más precisión?\n");
        System.out.println("   a. int");
        System.out.println("   b. double");
        System.out.println("   c. float");

        System.out.print("=> ");
        respuesta = teclado.next();

        if (respuesta.equalsIgnoreCase("b")) {
            puntos += 1;
            System.out.println("Correcto");
        } else {
            System.out.println("Incorrecto");
        }

        System.out.println("\n\033[1m2.\033[0m ¿Cuál es el lenguaje que se utiliza para hacer consultas en las bases de datos?");
        System.out.println("   a) XML");
        System.out.println("   b) SELECT");
        System.out.println("   c) SQL");

        System.out.print("=> ");
        respuesta = teclado.next();

        if (respuesta.equalsIgnoreCase("c")) {
        puntos = puntos + 1;
        System.out.println("Correcto");
        } else {
        System.out.println("Incorrecto");
        }

        System.out.println("\n\033[1m3.\033[0m Para insertar un hiperenlace en una página se utiliza la etiqueta…");
        System.out.println("   a) href");
        System.out.println("   b) a");
        System.out.println("   c) link");

        System.out.print("=> ");
        respuesta = teclado.next();

        if (respuesta.equalsIgnoreCase("b")) {
        puntos = puntos + 1;
        System.out.println("Correcto");
        } else {
        System.out.println("Incorrecto");
        }

        System.out.println("\n\033[1m4.\033[0m ¿En qué directorio se encuentran los archivos de configuración de Linux?");
        System.out.println("   a) /etc");
        System.out.println("   b) /config");
        System.out.println("   c) /cfg");

        System.out.print("=> ");
        respuesta = teclado.next();

        if (respuesta.equalsIgnoreCase("a")) {
        puntos = puntos + 1;
        System.out.println("Correcto");
        } else {
        System.out.println("Incorrecto");
        }

        System.out.println("\n\033[1m5.\033[0m ¿Cuál de las siguientes memorias es volátil?");
        System.out.println("   a) RAM");
        System.out.println("   b) EPROM");
        System.out.println("   c) ROM");

        System.out.print("=> ");
        respuesta = teclado.next();

        if (respuesta.equalsIgnoreCase("a")) {
        puntos = puntos + 1;
        System.out.println("Correcto");
        } else {
        System.out.println("Incorrecto");
        }

        if (puntos == 1) {
        System.out.printf("\nHa obtenido %d punto.\n", puntos);
        } else {
        System.out.printf("\nHa obtenido %d puntos.\n", puntos);
        }
        teclado.close();
    }

}
