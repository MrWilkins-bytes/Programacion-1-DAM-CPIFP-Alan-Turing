package Ejercicio03.clases;

public class CuentaBancaria {

    private static final float SALDO_INICIAL = 0;

    private String titular;
    private float saldo;

    public CuentaBancaria(String titular) {
        this.titular = titular;
        this.saldo = SALDO_INICIAL;
    } 

    public void ingresar(float cantidad) {
        if (cantidad >= 0) {
        saldo += cantidad;
        } else {
            System.out.println("No se puede ingresar una cantidad negativa.");
        }
    }

    public void retirar(float cantidad) {
        if (cantidad > saldo) {
            System.out.printf("No se puede retirar %.2f €: saldo insuficiente. \n", cantidad);
        } else if (cantidad < 0) {
            System.out.print("No se puede retirar una cantidad negativa.\n");
        } else {
            saldo -= cantidad;
        }
    }

    public void consultarSaldo() {
        System.out.printf("Titular: %s - Saldo: %.2f €\n", titular, saldo);
    }



}