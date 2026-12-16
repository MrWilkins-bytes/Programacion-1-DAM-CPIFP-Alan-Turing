package Ejercicio14;

import Ejercicio14.clases.Bicicleta;
import Ejercicio14.clases.Coche;
import Ejercicio14.clases.Vehiculo;

public class Main {

    public static void main(String[] args) {

        Bicicleta bicicleta = new Bicicleta();
        Coche coche = new Coche();
        Vehiculo comoBici = new Vehiculo();
        Vehiculo comoCoche = new Vehiculo();

        bicicleta.recorrer(20);
        coche.recorrer(300);
        bicicleta.recorrer(26);

        System.out.println("KILÓMETROS RECORRIDOS");
        System.out.printf("Bicicleta: %d km\n", bicicleta.getkilometrosRecorridos());
        System.out.printf("Coche; %d km\n", coche.getkilometrosRecorridos());

        System.out.println();
        System.out.println("ACCIONES DE LOS VEHÍCULOS");
        bicicleta.hacerCaballito();
        coche.quemarRueda();

        comoBici = bicicleta;
        comoCoche = coche;

        System.out.println();
        System.out.println("COMPROBACIÓN DEL POLIMORFISMO");
        comoBici.desplazarse();
        comoCoche.desplazarse();

    }

}
