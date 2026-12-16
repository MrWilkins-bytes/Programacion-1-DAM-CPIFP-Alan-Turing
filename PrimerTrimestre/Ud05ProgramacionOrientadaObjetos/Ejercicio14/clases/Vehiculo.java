package Ejercicio14.clases;

public class Vehiculo {

    private static final int KILOMETROS_RECORRIDOS_INICIAL = 0;

    private int kilometrosRecorridos;

    public Vehiculo() {
        this.kilometrosRecorridos = KILOMETROS_RECORRIDOS_INICIAL;
    }

    /**
     * Método recorrer que suma una cantidad de kilometros a los kilometrosRecorridos
     * siempre que sea positivo.
     * @param cantidad
     */
    public void recorrer(int cantidad) {
        if (cantidad > 0 ) {
            this.kilometrosRecorridos += cantidad;
        }
    }

    /**
     * @return los kilométros acumulados
     */
    public int getkilometrosRecorridos() {
        return this.kilometrosRecorridos;
    }

    /**
     * Método que realiza un desplazamiento genérico. Las hijas lo sustituyen.
     */
    public void desplazarse() {
        System.out.println("El vehículo se está desplazando");
    }

}
