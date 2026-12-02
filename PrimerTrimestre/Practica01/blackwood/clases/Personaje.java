package clases;

public class Personaje {
    
    /* Atributos */
    private String nombre;
    private int energia;
    private int energiaMaxima;

    /**
     * @param energiaMaxima
     * @param nombre
     * @param energia
     */
    /* Constructor */
    public Personaje(String nombre, int energia) {

        this.nombre = nombre;
        this.energia = energia;
        this.energiaMaxima = energiaMaxima ;

    }

    /**
     * 
     * @return
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * 
     * @return
     */
    public int getEnergia() {
        return energia;
    }

    /**
     * 
     * @return
     */
    public int getEnergiaMaxima() {
        return energiaMaxima;
    }

    /**
     * Metodo para poder simular la probabilidad de tirar una dado de 6 caras.
     * @return
     */
    public int tirarDado() {
        
        int valorDadoTirado ;
        valorDadoTirado = (int) ((Math.random() * 6) + 1) ;
        System.out.printf("\n\uD83C\uDFB2 [ %d ]", valorDadoTirado) ;
        return valorDadoTirado;
    }

    /**
     * 
     * @param cantidad
     * @return
     */
    public boolean recibirDanio(int cantidad) {
        this.energia -= cantidad;

        if(energia > 0){
            energia = 0 ;
        }
        
        return energia > 0 ;
    }

    /**
     * 
     * @return
     */
    public boolean estaVivo() {
        return energia > 0 ;
    }

    


}
