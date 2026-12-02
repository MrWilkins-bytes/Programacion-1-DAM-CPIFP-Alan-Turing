import java.util.Scanner;

public class Ejercicio14 {
    
    public static final String TITULO = "\033[1mTEST DE FIDELIDAD\033[0m";
    public static final String SEPARADOR = "=================";
    public static final int PUNTOS_POR_VERDADERO = 3;
    public static final int LIMITE_FIEL = 10;
    public static final int LIMITE_DUDA = 22;

    public static void main(String[] args) {
        
        char respuesta;
        int puntos;
        Scanner teclado = new Scanner(System.in);

        puntos = 0;

        System.out.printf("\n%s\n%s\n", TITULO, SEPARADOR);
        System.out.println();
        System.out.println("Este programa te dirá si hay probabilidad de que tu pareja te esté siendo infiel.");
        System.out.println();

        System.out.println("Tu pareja parece estar más inquieta de lo normal sin ningún motivo aparente.");
        System.out.print("(v)erdadero o (f)also: ");
        respuesta = teclado.next().toLowerCase().charAt(0);
        if (respuesta == 'v') {
            puntos += PUNTOS_POR_VERDADERO;
        }

        System.out.println("2. Ha aumentado sus gastos de vestuario.");
        System.out.print("(v)erdadero o (f)also: ");
        respuesta = teclado.next().toLowerCase().charAt(0);
        if (respuesta == 'v') {
            puntos += PUNTOS_POR_VERDADERO;
        }

        System.out.println("3. Ha perdido el interés que mostraba anteriormente por ti.");
        System.out.print("(v)erdadero o (f)also: ");
        respuesta = teclado.next().toLowerCase().charAt(0);
        if (respuesta == 'v') {
            puntos += PUNTOS_POR_VERDADERO;
        }

        System.out.print("4. Ahora se afeita y asea con más frecuencia (si es hombre) o ahora se arregla ");
        System.out.println("el pelo y asea con más frecuencia (si es mujer).");
        System.out.print("(v)erdadero o (f)also: ");
        respuesta = teclado.next().toLowerCase().charAt(0);
        if (respuesta == 'v') {
            puntos += PUNTOS_POR_VERDADERO;
        }

        System.out.println("5. No te deja que mires la agenda de su teléfono móvil.");
        System.out.print("(v)erdadero o (f)also: ");
        respuesta = teclado.next().toLowerCase().charAt(0);
        if (respuesta == 'v') {
            puntos += PUNTOS_POR_VERDADERO;
        }

        System.out.println("6. A veces tiene llamadas que dice no querer contestar cuando estas tú delante.");
        System.out.print("(v)erdadero o (f)also: ");
        respuesta = teclado.next().toLowerCase().charAt(0);
        if (respuesta == 'v') {
            puntos += PUNTOS_POR_VERDADERO;
        }

        System.out.println("7. Últimamente se preocupa más en cuidar la línea y/o estar bronceado/a.");
        System.out.print("(v)erdadero o (f)also: ");
        respuesta = teclado.next().toLowerCase().charAt(0);
        if (respuesta == 'v') {
            puntos += PUNTOS_POR_VERDADERO;
        }

        System.out.println("8. Muchos días viene tarde después de trabajar porque dice tener mucho más trabajo.");
        System.out.print("(v)erdadero o (f)also: ");
        respuesta = teclado.next().toLowerCase().charAt(0);
        if (respuesta == 'v') {
            puntos += PUNTOS_POR_VERDADERO;
        }

        System.out.println("9. Has notado que últimamente se perfuma más.");
        System.out.print("(v)erdadero o (f)also: ");
        respuesta = teclado.next().toLowerCase().charAt(0);
        if (respuesta == 'v') {
            puntos += PUNTOS_POR_VERDADERO;
        }

        System.out.println("10. Se confunde y te dice que ha estado en sitios donde no ha ido contigo.");
        System.out.print("(v)erdadero o (f)also: ");
        respuesta = teclado.next().toLowerCase().charAt(0);
        if (respuesta == 'v') {
            puntos += PUNTOS_POR_VERDADERO;
        }

        System.out.println();
        if (puntos <= LIMITE_FIEL) {
            System.out.println("¡Enhorabuena! Tu pareja parece ser totalmente fiel.");
        } else if (puntos <= LIMITE_DUDA) {
            System.out.print("Quizás existe el peligro de otra persona en su vida o en su mente, ");
            System.out.println("aunque seguramente será algo sin importancia. No bajes la guardia.");
        } else {
            System.out.print("Tu pareja tiene todos los ingredientes para estar viviendo un romance con ");
            System.out.print("otra persona. Te aconsejamos que indagues un poco más y verigües qué es lo que ");
            System.out.println("está pasando por su cabeza.");
        }
        teclado.close();
    }
}