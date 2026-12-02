import java.util.Scanner;
public class Ejercicio04 {

    public static void main(String[] args) {
        
        float a;
        float b;
        float x;
        Scanner teclado = new Scanner(System.in);

        System.out.println("El programa resuelve ecuaciones de primer grado (del tipo ax + b = 0)");

        System.out.print("Introduzca el valor de a: ");
        a = teclado.nextFloat();

        System.out.print("Ahora introduzca el valor de b: ");
        b = teclado.nextFloat();

        if (a != 0 && b != 0) {
            x = -b / a;
            System.out.println("x = " + x);
        } else {
            System.out.println("Esta ecuación no tiene solución real.");
        }
        teclado.close();
    }


}
