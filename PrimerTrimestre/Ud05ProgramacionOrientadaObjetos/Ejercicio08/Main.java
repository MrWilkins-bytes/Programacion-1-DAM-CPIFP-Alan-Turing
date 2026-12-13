package Ejercicio08;

import Ejercicio08.clases.Pizza;

public class Main {
    
    public static void main(String[] args) {
        
        Pizza margatira = new Pizza("margarita", "mediana");
        Pizza funghi = new Pizza("funghi", "familiar");
        Pizza cuatroQuesos = new Pizza("cuatro quesos", "mediana");

        funghi.servir();

        System.out.println("PEDIDOS DE PIZZA");
        System.out.println(margatira);
        System.out.println(funghi);
        System.out.println(cuatroQuesos);

        System.out.println();
        System.out.println("INTENTO DE SERVIR NUEVAMENTE");
        funghi.servir();
        
    }

}
