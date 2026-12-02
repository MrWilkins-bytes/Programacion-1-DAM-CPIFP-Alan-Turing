import java.util.Scanner;

public class Ejercicio18 {

  public static final int MAXIMO = 99999;

  public static void main(String[] args) {

    int numero;
    boolean capicua;
    Scanner teclado = new Scanner(System.in);

    System.out.print("Introduce un número entero (de 5 cifras como máximo): ");
    numero = teclado.nextInt();

    if (numero < 0 || numero > MAXIMO) {
      System.out.println("El número debe ser positivo y de 5 cifras como máximo.");
    } else {
      if (numero < 10) {
        capicua = true;
      } else if (numero < 100) {
        capicua = numero / 10 == numero % 10;
      } else if (numero < 1000) {
        capicua = numero / 100 == numero % 10;
      } else if (numero < 10000) {
        capicua = numero / 1000 == numero % 10 && (numero / 100) % 10 == (numero / 10) % 10;
      } else {
        capicua = numero / 10000 == numero % 10 && (numero / 1000) % 10 == (numero / 10) % 10;
      }

      if (capicua) {
        System.out.println("El número introducido es capicúa.");
      } else {
        System.out.println("El número introducido no es capicúa.");
      }
    }
    teclado.close();
  }
}