package Ejercicio08.clases;

public class Pizza {
    
    private static final String ESTADO_PEDIDA = "pedida";
    private static final String ESTADO_SERVIDA = "servida";

    private String tipo;
    private String tamano;
    private String estado;

    public Pizza(String tipo, String tamano) {
        this.tipo = tipo;
        this.tamano = tamano;
        this.estado = ESTADO_PEDIDA;
    }

    public void servir() {
        if (this.estado.equals(ESTADO_SERVIDA)) {
            System.out.printf("La pizza %s ya ha sido servida.\n", this.tipo);
        } else {
            this.estado = ESTADO_SERVIDA;
        }
    }

    public String toString() {
        return "Pizza " + this.tipo + ", " + this.tamano + ", " + this.estado;
    }

}
