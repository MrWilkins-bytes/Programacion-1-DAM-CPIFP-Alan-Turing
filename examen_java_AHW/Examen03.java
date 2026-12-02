import java.util.Date;
import java.util.Scanner ;
public class Examen03 {
    public static void main(String[] args) {

        String nombre;
        String codigo;
        int anio;
        String antiguedad;


        Scanner entrada = new Scanner ;
        System.out.println("Nombre del robot: ") ;
        nombre = entrada.nextLine() ;
        System.out.println("Codigo del idenfitifacion: ") ;
        codigo = entrada.nextLine() ;
        System.out.println("Anio de fabricacion: ") ;
        anio = entrada.nextInt() ;
        System.out.println("Autonomia: ") ;
        System.out.println("Consumo (kWh/h): ") ;
        System.out.println("¿Tiene inteligencia aritificail (si/no)?") ;
        ia = entrada.nextLine() ; 

        System.out.printf("============================\n") ;
        System.out.printf("\uD83E\uDD16 FICHA DEL ROBOT\n") ;
        System.out.printf("============================\n") ;
        System.out.printf("Nombre: \n") ;
        System.out.printf("Codigo: \n") ;
        System.out.printf("Anio de fabricacion: \n") ;
        System.out.printf("Antiguedad: %d\n", (2026 - anio)) ;
        System.out.printf("Autonomia: \n") ;
        System.out.printf("Autonomia en minutos: \n") ;
        System.out.printf("Consumo total: \n");
        System.out.printf("Inteligencia artificial: %s\n", ia ) ;
        System.out.printf("----------------------------\n") ;
        System.out.printf("Coste por hora: \n", ) ;
        System.out.printf("COSTE ELECTRICO: \n", ) ;
        System.out.printf("Energia del turno: \n", ) ;
        System.out.printf("Coste del turno (8 h): \n", ) ;
        System.out.printf("============================\n");

        entrada.close() ;
    }    
}
