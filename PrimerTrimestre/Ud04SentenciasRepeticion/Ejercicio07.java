import java.util.Scanner;

public class Ejercicio07 {
    
    public static void main(String[] args) {
        
        float numero;
        float suma;
        int cantidad;
        float media;
        Scanner teclado = new Scanner(System.in);

        suma = 0;
        cantidad = 0;

        System.out.println("Este programa calcula la media de los números positivos introducidos.");
        System.out.println("Para parar, introduzca un número negativo.");
        System.out.println("Vaya introduciendo número:");
        
        do {
            numero = teclado.nextFloat();

            if (numero >= 0) {
                suma += numero;
                cantidad++;
            }
        } while (numero >= 0);

        if (cantidad == 0) {
            System.out.println("No se ha introducido ningún número");
        } else {
            media = suma / cantidad;
            System.out.println("La media de los números introducidos es " + media);
        }
        teclado.close();
    }

}
