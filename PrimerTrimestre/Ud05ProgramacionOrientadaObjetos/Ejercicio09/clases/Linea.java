package Ejercicio09.clases;

public class Linea {
    
    private Punto inicio;
    private Punto fin;

    public Linea(Punto inicio, Punto fin) {
        this.inicio = inicio;
        this.fin = fin;
    }

    public String toString() {
        return "Línea formada por los puntos " + this.inicio + " y " + fin;
    }

}
