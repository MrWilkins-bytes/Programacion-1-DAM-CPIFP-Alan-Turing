package Ejercicio10;

import Ejercicio10.clases.CuentaCorriente;

public class Main {
    
    public static void main(String[] args) {
        
        CuentaCorriente primera = new CuentaCorriente();
        CuentaCorriente segunda = new CuentaCorriente(1500);
        CuentaCorriente tercera = new CuentaCorriente(6000);

        System.out.println(primera);
        System.out.println(segunda);
        System.out.println(tercera);

        primera.ingresar(2000);
        segunda.cargo(600);
        tercera.ingresar(75);
        primera.cargo(55);
        segunda.transferencia(tercera, 100);

        System.out.println(primera);
        System.out.println(segunda);
        System.out.println(tercera);

    }

}
