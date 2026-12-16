package Ejercicio13.clases;

public class Animal {

    /**
     * Atributos del Objeto Animal.
     */
    private String nombre;

    /**
     * Constructor Animal.
     * @param nombre
     */
    public Animal(String nombre) {
        this.nombre = nombre;
    }

    /**
     *
     * @return el nombre del animal.
     */
    public String getNombre() {
        return this.nombre;
    }

    /**
     * Método que realiza el sonido génerico. Las hijas lo sustituyen.
     */
    public void hacerSonido() {
        System.out.println("El animal hace un sonido");
    }

}
