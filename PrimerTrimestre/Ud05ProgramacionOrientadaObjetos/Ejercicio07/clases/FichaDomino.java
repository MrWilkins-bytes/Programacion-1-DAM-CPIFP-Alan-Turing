package Ejercicio07.clases;

public class FichaDomino {
    
    private static final int LADO_EN_BLANCO = 0;

    private int ladoIzquierdo;
    private int ladoDerecho;

    public FichaDomino(int ladoIzquierdo, int ladoDerecho) {
        this.ladoIzquierdo = ladoIzquierdo;
        this.ladoDerecho = ladoDerecho;
    }

    public void voltear() {
        int auxiliar;
        auxiliar = ladoIzquierdo;
        ladoIzquierdo = ladoDerecho;
        ladoDerecho = auxiliar;
    }

    public boolean encaja(FichaDomino otra) {
        boolean coincide;

        coincide = ladoIzquierdo == otra.ladoIzquierdo
            || ladoIzquierdo == otra.ladoDerecho
            || ladoDerecho == otra.ladoIzquierdo
            || ladoDerecho == otra.ladoDerecho;
        
        return coincide;
    }

    public String toString() {
        return "[" + representar(ladoIzquierdo) + "|" + representar(ladoDerecho) + "]";
    }

    private String representar(int lado) {
        String texto;

        if (lado == LADO_EN_BLANCO) {
            texto = " ";
        } else {
            texto = Integer.toString(lado);
        }

        return texto;
    }

}