public class Ejercicio03 {
    
    public static final int CANTIDAD = 10;
    public static final int MINIMO = 1;
    public static final int MAXIMO = 100;

    public static void main(String[] args) {
        
        int[] vector;

        vector = generar();
        mostrar(vector);

    }

    private static int[] generar() {

        int indice;
        int[] vector;
        vector = new int[CANTIDAD];

        for(indice = 0; indice < vector.length;indice++) {
            vector[indice] = aleatorio(MINIMO, MAXIMO);
        }

        return vector;
    }

    private static int aleatorio(int maximo, int minimo) {

        return (int) (Math.random() * (maximo - minimo + 1) + minimo);
    }

    private static void mostrar(int[] vector) {

        int indice;

        for(indice = 0; indice < vector.length; indice++) {
            System.out.print(vector[indice]);
            
            if (indice < vector.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

}
