package clases;

public class Investigador {
    
    private int cargas ;
    private int botiquines; 
    private int puntuacion;
    private int fantasmasCapturados;

    public Investigador(String nombre) {
        this.cargas = cargas ;
        this.botiquines = botiquines ;
        this.puntuacion = puntuacion ;
        this.fantasmasCapturados = fantasmasCapturados ;
    }
    /**
     * 
     * @return
     */
    public int getCargas() {
        return cargas ;
    }
    /**
     * 
     * @return
     */
    public int getBotiquines() {
        return botiquines ;
    }
    /**
     * 
     * @return
     */
    public int getPuntuacion() {
        return puntuacion ;
    }
    /**
     * 
     * @return
     */
    public int getFantasmasCapturados() {
        return fantasmasCapturados ;
    }
    public boolean gastarCarga() {
        this.carga 

        if (cargas == 0) {
            return false ;
        }
    }
}
