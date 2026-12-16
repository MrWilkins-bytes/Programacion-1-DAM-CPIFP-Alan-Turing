package Ejercicio13;

import Ejercicio13.clases.Animal;
import Ejercicio13.clases.Gato;
import Ejercicio13.clases.Perro;
import Ejercicio13.clases.Vaca;

public class Main {

    public static void main(String[] args) {

        Perro toby = new Perro("Toby");
        Gato misi = new Gato("Misi");
        Vaca lola = new Vaca("Lola");
        Animal animal1 = new Animal("Animal1");
        Animal animal2 = new Animal("Animal2");
        Animal animal3 = new Animal("Animal3");

        System.out.println("ANIMALES");
        System.out.println("Nombre: " + toby.getNombre());
        toby.hacerSonido();
        System.out.println();
        System.out.println("Nombre: " + misi.getNombre());
        misi.hacerSonido();
        System.out.println();
        System.out.println("Nombre: " + lola.getNombre());
        lola.hacerSonido();

        animal1 = toby;
        animal2 = misi;
        animal3 = lola;

        System.out.println();
        System.out.println("POLIMORFISMO");
        animal1.hacerSonido();
        animal2.hacerSonido();
        animal3.hacerSonido();

    }

}
