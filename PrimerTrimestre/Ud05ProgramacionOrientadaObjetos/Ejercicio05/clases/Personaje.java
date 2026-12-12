package Ejercicio05.clases;

public class Personaje {

    private static final int VIDA_INICIAL = 100;
    private static final int VIDA_MINIMA = 0;
    private static final int VIDA_MAXIMA = 100;

    private String nombre;
    private int vida;
    private int fuerza;

    public Personaje(String nombre, int fuerza) {
        this.nombre = nombre;
        this.vida = VIDA_INICIAL;
        this.fuerza = fuerza;
    }

    public void mostrarEstado() {
        System.out.println(this.nombre + " - Vida: " + this.vida + " - Fuerza: " + this.fuerza);
    }

    public void recibirDanio(int danio) {
        if (danio > 0) {
            if (this.vida - danio < VIDA_MINIMA) {
            this.vida = VIDA_MINIMA;
            } else {
            this.vida -= danio;
            }
        }
    }

    public void curar(int curar) {
        if (curar < 100) {
            if (this.vida + curar > VIDA_MAXIMA) {
                this.vida = VIDA_MAXIMA;
            } else {
                this.vida += curar;
            }
        }
    }

    public void atacar(Personaje enemigo) {
        enemigo.recibirDanio(fuerza);
    }
}
