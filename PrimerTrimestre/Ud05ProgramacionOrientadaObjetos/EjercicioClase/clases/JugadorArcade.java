package EjercicioClase.clases;

public abstract class JugadorArcade {

    private static final int VIDAS = 5 ;
    private static final int ENERGIA = 100 ;
    private static final  String CORAZON = "\u2764\ufe0f" ;

    private String nombre ;
    private int vidas ;
    private int energia ;
    private int puntuacion ;

    /**
     * @param nombre 
     */
    public JugadorArcade(String nombre) {
        this.nombre = nombre ;
        this.vidas = VIDAS ;
        this.energia = ENERGIA ;
        this.puntuacion = 0 ;
    }

    /**
     * @param cantidad
     */
    public void recibirDanio(int cantidad) {
        this.energia -= cantidad ;
        if (this.energia <= 0){
            this.vidas -- ;
            this.energia = ENERGIA ;
        }
    }
    /**
     * 
     * @param cantidad
     */
    public void recargarEnergia(int cantidad) {
        this.energia += cantidad ;
        if (this.energia > 100) {
            this.energia = 100 ;
        }
    }
    /**
     * @param puntos
     */
    public void ganarPuntos(int puntos) {
        this.puntuacion += puntos ;
    }

    /**
     * Pacman | ❤️❤️❤️❤️❤️
     */
    public void mostrarPantalla() {

        //Nombre 
        System.out.printf("%.15s | ", this.nombre) ;

        //Mostramos tantos corazones como vidas
        for (int i = 0 ; i < this.vidas ; i++){
            System.out.print(CORAZON) ;
        }

        //Mostramos la puntuación
        System.out.printf(" | %d ptos.\n", this.puntuacion) ;

        //Mostramos la energía 
        for (int i = 0 ; i < ENERGIA ; i += 10) {
            System.out.print(i );
        } 

    }

    /**
     * @return
     */
    public boolean sigueJugando() {
        return this.vidas < 0 ;
    }
}
