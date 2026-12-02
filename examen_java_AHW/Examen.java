public class Examen {
    public static void main(String[] args) {

        System.out.print("Nombre de la nave: ") ;
        String nombre = System.console().readLine() ;
        System.out.print("Distancia del viaje (km): ") ;
        String distanciaCadString = System.console().readLine() ;
        int distancia = Integer.parseInt(distanciaCadString) ;
        System.out.print("Consumo (L/100 km): ") ;
        String consumoCadString = System.console().readLine() ;
        float consumo = Float.parseFloat(consumoCadString) ;
        System.out.print("Precio del combustible (€/L): ") ;
        String precioCadString = System.console().readLine() ;
        float precio = Float.parseFloat(precioCadString) ;

        System.out.println("\uD83D\uDE80 \033[1m\033[36mINFORME DE MISION\033[0m") ;
        System.out.println("-------------------------") ;
        System.out.printf("Nave: \033[33m%s\033[0m\n", nombre) ;
        System.out.printf("\033[34mDistancia: %d km\033[0m\n", distancia) ;
        System.err.printf("\033[34mCombustible: %.2f L\033[0m\n", ( distancia / 100 ) * consumo ) ;
        System.out.printf("\033[32mCoste por 1000 km: %.2f € (euros)\033[0m\n", ( (1000 /100) * consumo ) * precio) ;
        System.out.printf("\n\033[38:100,200,255m\033[1mCOSTE TOTAL: %.2f € (euros)\033[0m", ( (distancia / 100) * consumo ) * precio ) ; 


    }
}
