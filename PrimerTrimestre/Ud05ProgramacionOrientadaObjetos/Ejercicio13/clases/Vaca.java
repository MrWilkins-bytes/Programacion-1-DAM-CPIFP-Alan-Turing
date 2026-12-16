package Ejercicio13.clases;

public class Vaca extends Animal {

    /**
     * Constructor de Vaca.
     * @param nombre
     */
    public Vaca(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Muuu, muuu");
    }
}
