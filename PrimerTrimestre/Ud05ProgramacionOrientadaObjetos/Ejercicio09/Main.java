package Ejercicio09;

import Ejercicio09.clases.Linea;
import Ejercicio09.clases.Punto;

public class Main {
    
    public static void main(String[] args) {
        
        Punto origen = new Punto(4.21, 7.3);
        Punto destino = new Punto(-2, 1.66);
        Linea linea = new Linea(origen, destino);

        System.out.println(linea);

    }

    /*
    * La clase Linea tiene una relación de composición o asociación con la clase Punto,
    * ya que utiliza dos objetos Punto para representar sus extremos (inicio y fin).
    * No sería correcto afirmar que una línea es un punto, porque no existe una
    * relación de herencia entre ambas clases. Un punto representa una posición
    * en el espacio, mientras que una línea representa una distancia entre dos
    * puntos.
    */
}
