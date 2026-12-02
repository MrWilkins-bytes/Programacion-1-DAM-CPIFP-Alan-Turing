  // Escribe un programa que muestre por pantalla 10 palabras en inglés
  // junto a su traducción al castellano. En dos columnas alineadas a la izquierda.

public class Ejercicio03 {
    
    public static void main(String[] args) {

        /* Utilizando salto tabulación 
        System.out.println("Con tabulación");
        System.out.println("computer\tordenador");
        System.out.println("student\t\talumno/a");
        System.out.println("cat\t\tgato");
        System.out.println("dog\t\tperro");
        System.out.println("machine\t\tmáquina");
        System.out.println("penquin\t\tpinguino");
        System.out.println("light\t\tluz");
        System.out.println("green\t\tverde");
        System.out.println("book\t\tlibro");
        System.out.println("pyramid\t\tpirámide"); */

        // Otra forma de hacerlo con mas control 
        // %-16S%s --> 's' = String, '16' → ocupa como mínimo 16 caracteres, '-' → alinea el texto a la izquierda
        // Entonces lo que ocurre es que las palabras en inglés ocupan mínimo 16 caracteres alineado a la izquierda
        // y por lo tanto justo en el espacio 17 comienza las palabras en español.
        System.out.println("Con formato: ");
        System.out.printf("%-16s%s\n", "computer", "ordenador");
        System.out.printf("%-16s%s\n", "student", "alumno/a");
        System.out.printf("%-16s%s\n", "cat", "gato");
        System.out.printf("%-16s%s\n", "dog", "perro");
        System.out.printf("%-16s%s\n", "machine", "máquina");
        System.out.printf("%-16s%s\n", "penquin", "pinguino");
        System.out.printf("%-16s%s\n", "light", "luz");
        System.out.printf("%-16s%s\n", "green", "verde");
        System.out.printf("%-16s%s\n", "book", "libro");
        System.out.printf("%-16s%s\n", "pyramid", "pirámide");
        
    }
}

