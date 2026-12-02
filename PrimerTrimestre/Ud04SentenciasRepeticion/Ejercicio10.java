import java.util.Scanner;

public class Ejercicio10 {
    
    public static final int NUMEROS_MAX = 10;

    public static void main(String[] args) {
        
        int numero;
        int indice;
        int negativo;
        int positivo;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce 10 números enteros: ");

        negativo = 0;
        positivo = 0;

        for (indice = 0; indice < NUMEROS_MAX; indice++){
            numero = teclado.nextInt();
            
            if (numero < 0) {
                negativo++;
            } else if (numero > 0){
                positivo++;
            }
        }

        System.out.printf("Has introducido %d positivos y %d negativos", positivo, negativo);
        
        teclado.close();
    }

}
