import clases.Personaje;

public class Main {

    public static void main(String[] args) {
     
        Personaje test = new Personaje( "Alex", 100) ;

        System.out.printf("%s , %d " ,test.getNombre(), test.getEnergia()) ;
        test.tirarDado() ;
    }

}
