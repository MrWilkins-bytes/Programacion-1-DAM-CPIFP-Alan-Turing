package Ejercicio01.clases;

public class Telefono {
    
    private static final int CONSUMO_POR_MINUTO = 2;
    private static final int BATERIA_MINIMA = 0;
    private static final int BATERIA_MAXIMA = 100;
    private static final int BATERIA_INCIAL = 100;


    private String marca;
    private String modelo;
    private int bateria;

    public Telefono (String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria = BATERIA_INCIAL;
    }
    

    public void mostrarInformacion() {
        System.out.println(this.marca + " " + this.modelo + " - " + "Batería: " + this.bateria + " %");
    }

    public void usar(int minutos) {
        int consumo;

        consumo = minutos * CONSUMO_POR_MINUTO;
        if (bateria - consumo < BATERIA_MINIMA) {
            bateria = BATERIA_MINIMA;
        } else {
            bateria = bateria - consumo;
        }
    }

    public void cargar(int puntos) {
        if (puntos > 0) {
            if (bateria + puntos > BATERIA_MAXIMA) {
                bateria = BATERIA_MAXIMA;
            } else {
                bateria = bateria + puntos;
            }
        }
    }
}
