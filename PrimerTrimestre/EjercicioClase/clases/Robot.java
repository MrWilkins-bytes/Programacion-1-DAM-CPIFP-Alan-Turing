package clases;

public class Robot {

    private String identificador ;
    private String nombre ;
    private int bateria ;

    public Robot(String id, String nombre, int bateria) {

        this.identificador = id ;
        this.nombre = nombre ;

        if ((bateria < 0 ) || (bateria > 100 )) {
            this.bateria = 100 ;
        } else {
            this.bateria = bateria ;
        }
    }

    public void recargar() {

        this.bateria += 20 ; 
        if (this.bateria > 100) {
            this.bateria = 100 ;
        }

        System.out.printf("Bateria actual: %d%%\n", this.bateria) ;

    }

    /**
     * Mostrar el nombre del robot y el tanto por cierto de batería
     * [####------] 40%
     * [#########-] 90% 
     */
    public void estadoBateria() {

        int i ; 

        for(i = 0 ; i < 10 ; i++) {
            System.out.print(((i*10) < this.bateria)?'#':'-') ;
        }

        System.out.printf("%s: %d%%\n", this.nombre, this.bateria) ;
    
    }

    public void limpiar(int zonas) {



    }
    /**
     * Devuelve información sobre el robot (ID, nombre, batería)
     * @return
     */
    @Override 
    public String toString() {
        return String.format("Identificador: %s\nNombre: %s\nBatería (0-100): %d\n", this.identificador, this.nombre, this.bateria) ;
    }

}