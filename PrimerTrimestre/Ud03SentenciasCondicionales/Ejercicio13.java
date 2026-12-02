import java.util.Scanner;

public class Ejercicio13 {
    
    public static void main(String[] args) {
        
        char caracter;
        int opcion;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Este programa pinta una pirámide.");
        System.out.print("Introduzca el carácter de relleno: ");
        caracter = teclado.next().charAt(0);
        System.out.println("Elija un tipo de pirámide: ");
        System.out.println("1. Con el vértice hacia arriba");
        System.out.println("2. Con el vértice hacia abajo");
        System.out.println("3. Con el vértice hacia la izquierda");
        System.out.println("4. Con el vértice hacia la derecha");
        System.out.print("? ");
        opcion = teclado.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("\nLa pirámide es:\n");
                System.out.printf("%4c\n", caracter);
                System.out.printf("%3c%c%c\n", caracter, caracter, caracter);
                System.out.printf("%2c%c%c%c%c\n", caracter, caracter, caracter, caracter, caracter, caracter);
                break;
            case 2:
                System.out.printf("\nLa pirámide es: \n");
                System.out.printf("%2c%c%c%c%c\n", caracter, caracter, caracter, caracter, caracter, caracter);
                System.out.printf("%3c%c%c\n", caracter, caracter, caracter);
                System.out.printf("%4c\n", caracter);
                break;
            case 3:
                System.out.printf("\nLa pirámide es: \n");
                System.out.printf("%3c\n", caracter);
                System.out.printf("%2c%c\n", caracter, caracter);
                System.out.printf("%c%c%c\n", caracter, caracter, caracter);
                System.out.printf("%2c%c\n", caracter, caracter);
                System.out.printf("%3c\n", caracter);
                break;
            case 4:
                System.out.printf("\nLa pirámide es: \n");
                System.out.printf("%c\n", caracter);
                System.out.printf("%c%c\n", caracter, caracter);
                System.out.printf("%c%c%c\n", caracter, caracter, caracter);
                System.out.printf("%c%c\n", caracter, caracter);
                System.out.printf("%c\n", caracter);
                break;
        
            default:
                System.out.println("La opción elegida no es correcta.");
                break;
        }
        teclado.close();
    }

}
