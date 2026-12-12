package Ejercicio01;

import Ejercicio01.clases.Telefono;

public class Main {

    public static void main(String[] args) {
    
        Telefono telefono1 = new Telefono("Samsung Galaxy", "A55");
        Telefono telefono2 = new Telefono("Apple", "Iphone 15");


    
        System.out.println("ESTADO INCIAL");
        telefono1.mostrarInformacion();
        telefono2.mostrarInformacion();
    
        telefono1.usar(15);
        telefono2.usar(30);
        telefono2.cargar(20);

        System.out.println();
        System.out.println("ESTADO FINAL");
        telefono1.mostrarInformacion();
        telefono2.mostrarInformacion();

    }
    
}
