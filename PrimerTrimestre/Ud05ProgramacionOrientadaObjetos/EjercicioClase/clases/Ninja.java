package EjercicioClase.clases;

public class Ninja extends JugadorArcade{
    
    /**
     * @param nombre
     */
    public Ninja(String nombre) {
        super(nombre) ;
    }

    /**
     * Incrementa la cantidad de puntos obtenida en un x% extra antes
     * de añadirla a la puntuación acumulada. Donde X está comprendido
     * entre 10 y 50.
     * @param puntos
     */
    @Override
    public void ganarPuntos(int puntos) {
        super.ganarPuntos((int) (puntos * 1.5)) ;
    }

}
