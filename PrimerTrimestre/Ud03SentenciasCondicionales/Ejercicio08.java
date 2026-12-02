import java.util.Locale;
import java.util.Scanner;
import java.lang.Math;

public class Ejercicio08 {

  public static void main(String[] args) {

    float a;
    float b;
    float c;
    float discriminante;
    float x;
    float x1;
    float x2;
    Scanner teclado = new Scanner(System.in).useLocale(Locale.ENGLISH);

    System.out.println("Este programa resuelve ecuaciones de segundo grado.");
    System.out.println("ax2 + bx + c = 0");
    System.out.println("Introduce los valores:");

    System.out.print("a = ");
    a = teclado.nextFloat();

    System.out.print("b = ");
    b = teclado.nextFloat();

    System.out.print("c = ");
    c = teclado.nextFloat();

    if (a == 0 && b == 0 && c == 0) {
        System.out.println("La ecuación tiene infinitas soluciones.");
    } else if (a == 0 && b == 0) {
        System.out.println("La ecuación no tiene solución.");
    } else if (a == 0) {
        x = -c / b;
        System.out.println("x = " + x);
    } else {
        discriminante = ((b * b) - (4 * a * c));

        if (discriminante < 0) {
            System.out.println("La ecuación no tiene soluciones reales.");
        } else {
            x1 = (float) (-b + Math.sqrt(discriminante)) / (2 * a);
            x2 = (float) (-b - Math.sqrt(discriminante)) / (2 * a);

            System.out.println("x1 = " + x1);
            System.out.println("x2 = " + x2);
      
        }
    }
    teclado.close();
  } 
}
