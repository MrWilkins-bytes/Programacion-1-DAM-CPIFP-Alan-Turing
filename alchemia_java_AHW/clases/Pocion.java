package clases;

public class Pocion {
    
    private String nombre ;
    private int ingredientes ;
    private int ingredientesPorDosis ;
    private int dosisFabricadas ;
    private int dosisFalladas ;

    /**
     * 
     * @param nombre
     * @param ingredientes
     * @param ingredientesPorDosis
     */
    public Pocion (String nombre, int ingredientes, int ingredientesPorDosis) {
        this.nombre = nombre ;
        this.ingredientes = ingredientes ;
        this.ingredientesPorDosis = ingredientesPorDosis ;

        this.dosisFabricadas = 0 ;
        this.dosisFalladas = 0 ;
    }
    
    /**
     * 
     * @return
     */
    public int getIngredientes() {
        return ºingredientes;
    }

    /**
     * 
     * @param cantidad
     * @return
     */
    public boolean reponer(int cantidad) {
        boolean positivo = false ;
        
        if (cantidad >= 0) {
            this.ingredientes += cantidad ; 
            positivo = true ;
        }
        return positivo ;
    }
    
    /**
     * 
     * @return
     */
    public boolean fabricar() {
        boolean ingredientesSuficientes = false ;
        if (ingredientes >= ingredientesPorDosis) {
            ingredientes -= ingredientesPorDosis ;
            dosisFabricadas ++ ;

            ingredientesSuficientes = true ;
        }

        return ingredientesSuficientes ;
    }

    /**
     * 
     * @param dosis
     */
    public void fabricar(int dosis) {
        
        boolean ingredientesSuficientes = this.ingredientes >= this.ingredientesPorDosis ;

        if (ingredientesSuficientes) {
            for(dosisFabricadas = 0 ; dosisFabricadas < dosis ; dosisFabricadas++){
            }
        } else {
            dosisFalladas++;
        }
    }

    /**    (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    public String toString() {

        return String.format("=================\nPOCIÓN: " + nombre + "=================\n" + "Ingredientes disponibles: " + ingredientes + 
        "\nIngredientes por dosis: " + ingredientesPorDosis + "\nDosis Fabricadas: " + dosisFabricadas + "\nDosis fallidas: " + dosisFalladas) ;
    }

    public void mostrarEstadisticas() {
        int fila ;
        
        /**for () {

        } */
    }


}
