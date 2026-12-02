public class Examen02 {
    public static void main(String[] args) {

        System.out.print("Cliente: ") ;
        String cliente = System.console().readLine() ;
        System.out.print("Numero de entradas: ") ;
        String entradasCadString = System.console().readLine() ;
        int entradas = Integer.parseInt(entradasCadString) ;
        System.out.print("Menus de palomitas: ") ;
        String palomitasCadString = System.console().readLine() ;
        int palomitas = Integer.parseInt(palomitasCadString) ;
        System.out.print("Bebidas: ") ;
        String bebidasCadString = System.console().readLine() ;
        int bebidas = Integer.parseInt(bebidasCadString) ;
        
        float precioEntradas = (float) 8.50 ;
        float precioPalomitas = (float) 4.25 ;
        float precioBebidas = (float) 2.75 ;
        float descuentoEntradas = (float) (8.50 * 0.85) ;


        System.out.println("================================================") ;
        System.out.println("\t    \uD83C\uDFAC CINE ALAN TURING") ;
        System.out.println("================================================") ;
        System.out.printf("Cliente: %s\n", cliente) ;
        System.out.printf("\nProducto\t\tCant.\t\tImporte\n") ;
        System.err.println("------------------------------------------------") ;
        System.out.printf("Entradas \t\t   %d\t\t%.2f\n",entradas, entradas*precioEntradas) ;
        System.out.printf("Palomitas \t\t   %d\t\t%.2f\n",palomitas, palomitas*precioPalomitas) ;
        System.out.printf("Bebidas \t\t   %d\t\t%.2f\n",bebidas, bebidas*precioBebidas) ;
        System.out.println("------------------------------------------------") ;
        System.out.printf("Subtotal:\t\t\t\t%.2f\n",(entradas*precioEntradas)+(palomitas*precioPalomitas)+(bebidas*precioBebidas)) ;
        System.out.printf("Descuento entradas: \t\t\t%.2f\n", (( precioEntradas * entradas )) * 0.15 ) ;
        System.out.printf("\033[32m\033[1mTOTAL A PAGAR: \033[0m \t\t\t%.2f\n", (entradas*descuentoEntradas)+(palomitas*precioPalomitas)+(bebidas*precioBebidas) ) ;
        System.out.print("================================================") ;

    }
}
