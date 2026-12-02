public class Ejercicio01 {
    
    public static final int CANTIDAD = 12;

    public static void main(String[] args) {
        
       int[] num;
       
       num = crear();
       mostrar(num);

    }

    private static int[] crear() {
        int[] num;

        num = new int[CANTIDAD];
        num[0] = 39;
        num[1] = -2;
        num[4] = 0;
        num[6] = 14;
        num[8] = 5;
        num[9] = 120;

        return num;
    }

    private static void mostrar(int[] num) {

        int indice;

        for (indice = 0; indice < num.length; indice++) {
            System.out.println("num[" + indice + "] = " + num[indice]);
        }

        System.out.println("Los enteros que no se haninicializado valen 0.");
    }

}
