package Unidad01.EjercicioClase;

public class Candado {

    private static final int N = 4;

    public static void main(String[] args) {
        
        int[][] panel = new int[N][N];


    }

    public static void inicializar(int[][] panel) {

        for(int fil = 0; fil < N; fil++) {

        }
    }

    public static void mostrarPanel(int[][] panel) {

        // Dibujamos índices
        System.out.print("      ");
        for(int i = 0; i < N; i++) {
            System.out.printf("%d", i);
            }
        // Dibujamos la línea
        System.out.printf("\n +");
        System.out.println();

        for(int fil = 0; fil < N; fil++) {

        }

        for(int fil = 0; fil < N; fil ++) {
            for(int col = 0; col < N; col++) {
                System.out.printf("%d", panel[fil][col]);
            }
            System.out.println();
        }    
    }

}