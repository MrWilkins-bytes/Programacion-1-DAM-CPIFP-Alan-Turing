package Ejercicio13.clases;

public class Perro extends Animal {

    /**
     * Constructor de Perro.
     * @param nombre
     */
    public Perro(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Guau, guau");
    }

}
