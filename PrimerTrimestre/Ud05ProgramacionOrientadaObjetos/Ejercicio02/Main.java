package Ejercicio02;

import Ejercicio02.clases.Usuario;

public class Main {
    
    public static void main(String[] args) {

        Usuario ana = new Usuario("Ana López", 20, "ana@example.com");
        Usuario luis = new Usuario("Luis Pérez", 21, "luis@example.com");

        System.out.println("DATOS INICIALES");
        ana.mostrarInformacion();
        luis.mostrarInformacion();
     
        ana.cambiarNombre("Ana María López ");
        ana.cambiarCorreo("anamaria@example.com");
        luis.cumplirAnios();

        System.out.println();
        System.out.println("DATOS FINALES");
        ana.mostrarInformacion();
        luis.mostrarInformacion();

    }

}
