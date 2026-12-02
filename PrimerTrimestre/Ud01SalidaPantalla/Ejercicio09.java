/*Usando unicamente print, escribe un programa en Java que reproduzca
exactamente el siguiente contenido:
"Aprender Java" empieza por mostrar mensajes.
Carpeta del proyecto: C:\Java\Ejercicios
Archivo: C:\Java\Ejercicios\Salida.java
El profesor dijo: "Usa \n para cambiar de linea".
Para una tabulacion se utiliza \t.
Para escribir una barra invertida se utiliza \\.*/

public class Ejercicio09 {
    
    public static void main(String[] args) {
        
        /* tengo que combinar \\ para poder mostrar una barra invertida y tengo que poner \"\" para mostrar comillas */

        System.out.print("\"Aprender Java\" empieza por mostrar mensajes.\n");
        System.out.print("Archivo: C:\\Java\\Ejercicios\\Salida.java\n");
        System.out.print("El profesor dijo: \"Usa \\n para cambiar de línea \".\n");
        System.out.print("Para una tabulación se utiliza \\t.\n");
        System.out.print("Para escribir una barra invertida se utiliza \\\\.");

    }

}