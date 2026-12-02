import java.util.Scanner;

public class Ejercicio17 {
    
    public static void main(String[] args) {
        
        int altura;
        char caracter;
        int fila;
        int hueco;
        int columna;
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce la altura de la pirámide: ");
        altura = teclado.nextInt();
        System.out.print("Introduce el carácter de relleno: ");
        caracter = teclado.next().charAt(0);

        for (fila = 1; fila <= altura; fila++) {
            for(columna = 1; columna <= altura - fila; columna++) {
                System.out.print(" ");    
            }

            if (fila == 1 || fila == altura) {
                for(columna = 1; columna <= 2 * fila -1; columna++) {
                    System.out.print(caracter);
                }
            } else {
                System.out.print(caracter);
                hueco = 2 * fila - 3;

                for (columna = 1; columna <= hueco; columna++) {
                    System.out.print(" ");
                }

                System.out.print(caracter);
            }
            System.out.println();
        }
        teclado.close();
    }

}
