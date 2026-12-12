package Ejercicio03;

import Ejercicio03.clases.CuentaBancaria;

public class Main {

    public static void main(String[] args) {
        
        CuentaBancaria ana = new CuentaBancaria("Ana López");
        CuentaBancaria luis = new CuentaBancaria("Luis Pérez");

        ana.ingresar(500);
        luis.ingresar(300);
        ana.retirar(150);

        System.out.println("OPERACIONES NO PERMITIDAS");
        luis.retirar(1000);
        ana.ingresar(-10);

        System.out.println();
        System.out.println("SALDOS FINALES");
        ana.consultarSaldo();
        luis.consultarSaldo();

    }

}