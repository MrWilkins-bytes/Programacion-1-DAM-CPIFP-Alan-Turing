package Ejercicio11.clases;

public class Ameba {
    
    private static final int PESO_INICIAL = 3;
    private static final int GASTO_AL_COMER = 1;

    /*
     * Atributo de Ameba
     */
    private int peso;

    /**
     * Constructor de Ameba
     */
    public Ameba() {
        this.peso = PESO_INICIAL;
    }

    /**
     * 
     * @param microgramos
     */
    public void come(int microgramos) {
        this.peso += microgramos - GASTO_AL_COMER;
    }

    /**
     * 
     * @param comida
     */
    public void come(Ameba comida) {
        int engorde;

        engorde = comida.peso - GASTO_AL_COMER;
        this.peso += engorde;
        comida.peso = 0;
    }

    /**
     * 
     * @Override
     */
    public String toString() {
        return "Soy una ameba y peso " + this.peso + " microgramos.";
    }

}
