// Escribe un programa en Java que dibuje una consola portátil utilizando el carácter Unicode (\u2588) y espacios.
// Escribe los bloques consecutivos , sin separarlos, para que encajen y formen superficies continuas: 

public class Ejercicio11 {

    public static final String RESET = "\u001B[0m";
    public static final String CARCASA = "\u001B[38;2;180;110;255m";
    public static final String PANTALLA = "\u001B[38;2;80;220;255m";
    public static final String CRUCETA = "\u001B[38;2;70;140;255m";
    public static final String BOTON_DERECHO = "\u001B[38;2;255;210;60m";
    public static final String BOTON_INFERIOR = "\u001B[38;2;255;165;60m";

    public static void main(String[] args) {
        
        System.out.printf(" %s██████████ %s\n", CARCASA, RESET);
        System.out.printf("%s████████████%s\n", CARCASA, RESET);
        System.out.printf("%s██%s████████%s██%s\n", CARCASA, PANTALLA, CARCASA, RESET);
        System.out.printf("%s██%s████████%s██%s\n", CARCASA, PANTALLA, CARCASA, RESET);
        System.out.printf("%s██%s████████%s██%s\n", CARCASA, PANTALLA, CARCASA, RESET);
        System.out.printf("%s██%s████████%s██%s\n", CARCASA, PANTALLA, CARCASA, RESET);
        System.out.printf("%s████████████%s\n", CARCASA, RESET);
        System.out.printf("%s████████████%s\n", CARCASA, RESET);
        System.out.printf("%s██%s█%s█████████%s\n", CARCASA, CRUCETA, CARCASA, RESET);
        System.out.printf("%s█%s███%s████%s█%s███%s\n", CARCASA, CRUCETA, CARCASA, BOTON_DERECHO, CARCASA, RESET);
        System.out.printf("%s██%s█%s████%s█%s████%s\n", CARCASA, CRUCETA, CARCASA, BOTON_DERECHO, CARCASA, RESET);
        System.out.printf("%s████████████%s\n", CARCASA, RESET);
        System.out.printf("%s████%s█%s██%s█%s████%s\n", CARCASA, BOTON_INFERIOR, CARCASA, BOTON_INFERIOR, CARCASA, RESET);
        System.out.printf("%s████████████%s\n", CARCASA, RESET);
        System.out.printf(" %s██████████ %s\n", CARCASA, RESET);
    }

}