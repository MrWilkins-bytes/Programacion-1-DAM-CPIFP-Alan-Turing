package Ejercicio13.clases;

public class Gato extends Animal {

    /**
     * Constructor de Gato.
     * @param nombre
     */
    public Gato(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Miau, miau");
    }

}
