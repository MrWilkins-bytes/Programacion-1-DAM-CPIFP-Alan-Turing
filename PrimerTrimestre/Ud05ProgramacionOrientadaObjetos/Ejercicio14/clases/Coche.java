package Ejercicio14.clases;

public class Coche  extends Vehiculo {

    /**
     * Método dónde coche quema rueda.
     */
    public void quemarRueda() {
        System.out.println("El coche está quemando rueda");
    }

    /**
     * Coche sustituye el método desplazarse con su propio.
     */
    @Override
    public void desplazarse() {
        System.out.println("El coche circula por la carretera");
    }

}
