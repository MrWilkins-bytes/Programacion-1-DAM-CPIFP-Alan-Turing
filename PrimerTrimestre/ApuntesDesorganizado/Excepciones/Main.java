import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    private static final 

    public static void main(String[] args) {
    
        float[] semana ;
        semana = new float[7] ;
        float media = 0 ;
        Scanner entrada = new Scanner(System.in).useLocale(Locale.ENGLISH) ;

        String[] diasSemana = new String[] {"lunes", "martes", "miércoles", "jueves", "viernes"};

        /**dia[0] = "lunes" ;
        dia[1] = "martes" ;
        dia[2] = "miércoles" ;
        dia[3] = "jueves" ;
        dia[4] = "viernes" ;
        dia[5] = "sábado" ;
        dia[6] = "domingo" ;**/

        try {
            // Leemos temperaturas 
            leerVector(semana, entrada) ;

            //Mostramos la media, temperatura mínima y la máxima
            mostrarVector(semana) ;

            System.out.printf("La media es: %f\n") ;
            System.out.printf("Temperatura mínima: %f\n") ;
            System.out.println("Temperatura máxima: %f\n") ;

        } catch(InputMismatchException ime) {
            System.out.println("**ERROR: los valores introducidos tienen que ser de tipo numérico") ;
        }

        entrada.close() ;
    }

    public static float media(float[] vector) {

    }
    /**
     * 
     */
    public static void leerVector(float[] vector, Scanner entrada) {

        for(int i=0; i < vector.length; i++) {
            System.out.printf("Introduce la temperatura del %s: ", DIAS_SEMANA[i]) ;
            vector[i] = entrada.nextFloat() ;
        }
    }

    public static void mostrarVector(float vector[]) {
        
    }


}