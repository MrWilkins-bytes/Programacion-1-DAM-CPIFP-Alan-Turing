package Ejercicio02.clases;

public class Usuario {
    
    private String nombre;
    private int edad;
    private String correo;

    public Usuario(String nombre, int edad, String correo) {
        this.nombre = nombre;
        this.edad = edad;
        this.correo = correo;
    }

    public void mostrarInformacion() {
        System.out.printf("Nombre: %s - Edad: %d - Correo: %s \n", nombre, edad, correo);
    }

    public void cambiarNombre(String nombre) {
        this.nombre = nombre;
    }

    public void cambiarCorreo(String correo) {
        this.correo = correo;
    }

    public void cumplirAnios() {
        edad++;
    }

    
}
