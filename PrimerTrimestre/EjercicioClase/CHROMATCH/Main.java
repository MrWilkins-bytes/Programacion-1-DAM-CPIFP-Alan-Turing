import java.util.Scanner;

import clases.Tablero;

public class Main {

    public static void main(String[] args) {
        
        int dimension;
        Scanner teclado = new Scanner(System.in);
        System.out.print("\nIntroduce la dimensión de la matriz: ");
        dimension = teclado.nextInt();

        Tablero test = new Tablero(dimension);
        test.rellenarHuecos();
        test.mostrarTablero(); 

        teclado.close();
    }

}