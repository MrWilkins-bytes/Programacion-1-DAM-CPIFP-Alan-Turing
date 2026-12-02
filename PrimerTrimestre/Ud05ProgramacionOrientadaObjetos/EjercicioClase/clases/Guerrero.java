package EjercicioClase.clases;

public class Guerrero extends JugadorArcade{
    /**
     * @param nombre
     */
    public Guerrero(String nombre) {
        super(nombre) ;
    }

    /**
     * Reduce la cantidad de daño recibido a la mitad antes de aplicarla 
     * a la energía. Después aplicamos la misma regla base que hicimos
     * en la clase padre.
     * 0-50 1/3
     * 50-100 2/3
     * 
     */
    @Override 
    public void recibirDanio(int cantidad) {

        int valor = (int) Math.random() * 101 ;
        super.recibirDanio((int) ((valor<=50)?(cantidad*0.3f):(cantidad)));

        if (valor <= 50) {
            cantidad /= 3 ;
        } else {
            cantidad = (2 * cantidad) / 3 ;
        }

        this.energia -= cantidad ; 
    }
}
