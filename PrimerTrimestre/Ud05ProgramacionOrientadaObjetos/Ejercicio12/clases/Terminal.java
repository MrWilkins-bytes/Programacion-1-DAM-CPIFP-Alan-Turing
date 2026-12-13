package Ejercicio12.clases;

public class Terminal {
    
    private static final int TIEMPO_INICIAL = 0;

    /*
     * Atributos del Terminal
     */
    private String numero;
    private int segundosConversacion;

    /*
     * Constructor del Terminal 
     */
    public Terminal(String numero) {
        this.numero = numero;
        this.segundosConversacion = TIEMPO_INICIAL;
    }

    /**
     * 
     * @param destino
     * @param duracion
     */
    public void llamar(Terminal destino, int duracion) {
        if (duracion < 0 ) {
            System.out.println("No se puede llamar durante un tiempo negativo.");
        } else if (destino == this) {
            System.out.println("Un terminal no puede llamarse a sí mismo.");
        } else {
            this.segundosConversacion += duracion;
            destino.segundosConversacion += duracion;
        }
    }

    /**
     * @Override
     */
    public String toString() {
        return "Nº " + this.numero + " - " + segundosConversacion + "s de conversación";
    }

}
