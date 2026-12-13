package Ejercicio11;

import Ejercicio11.clases.Ameba;

public class Main {
    
    public static void main(String[] args) {
        
        Ameba primera = new Ameba();
        Ameba segunda = new Ameba();

        primera.come(2);
        System.out.println(primera);

        segunda.come(4);
        System.out.println(segunda);

        primera.come(segunda);
        System.out.println(primera);
        System.out.println(segunda);

        segunda.come(3);
        System.out.println(segunda);

    }

}
