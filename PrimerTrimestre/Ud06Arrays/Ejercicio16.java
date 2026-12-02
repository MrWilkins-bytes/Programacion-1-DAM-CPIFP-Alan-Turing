
import java.util.Scanner;

public class Ejercicio16 {

    public static final int MESES = 12 ;
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String[] meses = {
            "enero", "febrero", "marzo", "abril",
            "mayo", "junio", "julio", "agosto",
            "septiembre", "octubre", "noviembre", "diciembre"
        };

        int[] temperaturas = new int[MESES];

        for (int i = 0; i < temperaturas.length; i++) {
            System.out.print("Introduzca la temperatura media de " + meses[i] + ": ");
            temperaturas[i] = teclado.nextInt();
        }

        System.out.println("\nDIAGRAMA DE TEMPERATURAS\n");

        for (int i = 0; i < meses.length; i++) {
            System.out.printf("%15s |", meses[i]);

            for (int j = 0; j < temperaturas[i]; j++) {
                System.out.print("\u2584");
            }

            System.out.println(" " + temperaturas[i] + "ºC");
        }

        teclado.close();
    }
}

