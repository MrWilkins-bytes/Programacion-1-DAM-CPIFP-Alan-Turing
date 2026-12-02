public class Ejercicio02 {
    
    public static final int CANTIDAD = 10;

    public static void main(String[] args) {
        
        char[] simbolo;

        simbolo = crear();
        mostrar(simbolo);


    }

    private static char[] crear() {
        char[] simbolo;

        simbolo = new char[CANTIDAD];
        simbolo[0] = 'a';
        simbolo[1] = 'x';
        simbolo[4] = '@';
        simbolo[6] = ' ';
        simbolo[7] = '+';
        simbolo[8] = 'Q';

        return simbolo;

    }

    private static void mostrar(char[] simbolo) {

        int indice;

        for (indice = 0; indice < simbolo.length; indice++) {
            System.out.print("simbolo[" + indice + "] = ");

            if (simbolo[indice] == '\u0000') {
                System.out.println("nulo");
            } else {
                System.out.println("'" + simbolo[indice] + "'");
            }
        }

        System.out.println("Los caracteres que no se han inicializado valen nulo (código 0).");
    }

}
