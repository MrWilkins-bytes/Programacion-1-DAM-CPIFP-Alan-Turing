package Ejercicio04.clases;

public class Libro {
    private String titulo;
    private String autor;
    private boolean prestado;


    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.prestado = false;
    }

    public String estado() {
        String estado;
        if (prestado) {
            estado = "Prestado";
        } else {
            estado = "Disponible";
        }
        return estado;
    }
    public void mostrarInformacion() {
        System.out.println(titulo + " - " + autor + " - " + this.estado());
    }

    public void prestar() {
        if (prestado) {
            System.out.println("No se puede devolver " + titulo + ": ya está prestado.");
        } else {
            prestado = true;
        }
    }

    public void devolver() {
        if (prestado) {
            prestado = false;
        } else {
            System.out.println("No se puede devolver " + titulo + ": ya está disponible.");
        }
    }

    public boolean estaDisponible() {
        return !prestado;
    }
}
