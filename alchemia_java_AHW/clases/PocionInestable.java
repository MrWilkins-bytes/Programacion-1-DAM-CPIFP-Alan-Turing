package clases;
import clases.Pocion ;

public class PocionInestable extends Pocion  {

    private int semilla ;
    private int entropia ;

    public PocionInestable(String nombre, int ingredientes) {
        this.nombre = nombre;
        this.nombre = nombre ;
        this.ingredientes = ingredientes ;
        this.entropia = entropiaInicial ;
        semilla = (ingredientes + 5 + (int) (Math.random() * 10) + 1 ) % 11 ;
        entropiaInicial = (3 * semilla + 7) % 11 ;
    }
    
}
