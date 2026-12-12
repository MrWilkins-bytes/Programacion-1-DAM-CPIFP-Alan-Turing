package Ejercicio07;

import Ejercicio07.clases.FichaDomino;

public class Main {
    
    public static void main(String[] args) {
        
        FichaDomino ficha1 = new FichaDomino(6, 1);
        FichaDomino ficha2 = new FichaDomino(0, 4);
        FichaDomino ficha3 = new FichaDomino(3, 3);
        FichaDomino ficha4 = new FichaDomino(0, 1);

        System.out.println("FICHAS INICIALES");
        System.out.println("Ficha 1: " + ficha1);
        System.out.println("Ficha 2: " + ficha2);
        System.out.println("Ficha 3: " + ficha3);
        System.out.println("Ficha 4: " + ficha4);

        ficha2.voltear();

        System.out.println();
        System.out.println("VOLTEAMOS LA SEGUNDA FICHA");
        System.out.println("Ficha 2: " + ficha2);

        System.out.println();
        System.out.println("COMPROBACIÓN DE ENCAJES");
        System.out.println("¿La ficha 1 encaja con la ficha 4? " + respuesta(ficha1.encaja(ficha4)));
        System.out.println("¿La ficha 1 encaja con la ficha 3? " + respuesta(ficha1.encaja(ficha3)));
        System.out.println("¿La ficha 1 encaja con la ficha 2? " + respuesta(ficha1.encaja(ficha2)));

    }

    private static String respuesta(boolean encaja) {
        String texto;

        if (encaja) {
            texto = "si";
        } else {
            texto = "no";
        }

        return texto;
    }

}
