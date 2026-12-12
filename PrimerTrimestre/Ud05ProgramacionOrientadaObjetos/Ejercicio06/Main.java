package Ejercicio06;

import Ejercicio06.clases.Producto;

public class Main {
    
    public static void main(String[] args) {
        
        Producto teclado = new Producto("Teclado", 25);
        Producto raton = new Producto("Ratón", 15);

        System.out.println("ESTADO INICIAL");
        teclado.mostrarInformacion();
        raton.mostrarInformacion();

        teclado.reponer(20);
        raton.reponer(10);

        System.out.println();
        System.out.println("OPERACIONES");
        teclado.vender(5);
        raton.vender(15);
        teclado.cambiarPrecio(30);
        raton.reponer(-5);

        System.out.println();
        System.out.println("ESTADO FINAL (PRECIO DEL TECLADO ACTUALIZADO A 30,00 €");
        teclado.mostrarInformacion();
        raton.mostrarInformacion();

    }

}
