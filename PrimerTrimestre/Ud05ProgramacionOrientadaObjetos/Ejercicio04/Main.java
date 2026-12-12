package Ejercicio04;

import Ejercicio04.clases.Libro;

public class Main {
    
    public static void main(String[] args) {

        Libro principito = new Libro("El principito", "Antoine de Saint-Exupéry");
        Libro isla = new Libro("La isla del tesoro", "Robert Louis Stevenson");
        
        String disponibilidad;

        System.out.println("ESTADO INICIAL");
        principito.mostrarInformacion();
        isla.mostrarInformacion();

        System.out.println();
        System.out.println("GESTIÓN DE PRÉSTAMOS");
        principito.prestar();
        principito.prestar();
        principito.devolver();
        isla.devolver();

        if (principito.estaDisponible()) {
            disponibilidad = "disponible";
        } else {
            disponibilidad = "prestado";
        }

        System.out.println();
        System.out.printf("El primer libro está %s.\n", disponibilidad);

        System.out.println();
        System.out.println("ESTADO FINAL");
        principito.mostrarInformacion();
        isla.mostrarInformacion();

        }

}
