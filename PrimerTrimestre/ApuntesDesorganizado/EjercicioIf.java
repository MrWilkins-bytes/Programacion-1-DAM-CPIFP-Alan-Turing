public class EjercicioIf {

    public static void main(String[] args) {

        int nota ;
        Scanner entrada = new Scanner(System.in) ;

        System.out.print("Introduce la nota de tu examen: ") ;
        nota = entrada.nextInt() ;

        if (nota >= 5) {
            System.out.print("¡Enhorabuena! ¡has aprobado!") ;
        } else {
            System.out.print ("Lo siento :( Has suspendido.");
        }

        System.out.println( (nota<5)?"Lo siento :( Has suspendido.":"¡Enhorabuena! ¡has aprobado!") ;

        entrada.close() ;

    } 
}