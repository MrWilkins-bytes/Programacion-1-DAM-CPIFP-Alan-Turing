package Ejercicio05;

import Ejercicio05.clases.Personaje;

public class Main {
    
    public static void main(String[] args) {
        
        Personaje aria = new Personaje("Aria", 20);
        Personaje boris = new Personaje("Boris", 30);

        System.out.println("ESTADO INICIAL");
        aria.mostrarEstado();
        boris.mostrarEstado();

        aria.atacar(boris);

        System.out.println();
        System.out.println("TRAS EL ATAQUE DE ARIA");
        boris.mostrarEstado();

        boris.atacar(aria);
        aria.curar(20);

        System.out.println();
        System.out.println("ESTADO FINAL (TRAS CURAR 20 PUNTOS A ARIA)");
        aria.mostrarEstado();
        boris.mostrarEstado();
        
    }

}
