package Ejercicio14.clases;

public class Bicicleta extends Vehiculo {

    /**
     * Método dónde bicileta realiza un caballito.
     */
    public void hacerCaballito() {
        System.out.println("La bicicleta está haciendo un caballito");
    }

    /**
     * Bicicleta sustituye el método desplazarse con su propio.
     */
    @Override
    public void desplazarse() {
        System.out.println("La bicicleta avanza padeleando");
    }

}
