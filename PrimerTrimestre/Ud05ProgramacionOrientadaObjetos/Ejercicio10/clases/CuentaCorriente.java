package Ejercicio10.clases;

public class CuentaCorriente {
    
    private static final int SALDO_INICIAL = 0;
    private static final long PRIMER_NUMERO = 1_000_000_000L;
    private static final long CANTIDAD_DE_NUMEROS = 9_000_000_000L;

    private String numero;
    private float saldo;

    public CuentaCorriente() {
        this.saldo = SALDO_INICIAL;
        this.numero = generarNumero();
    }

    public CuentaCorriente(float saldo) {
        this.numero = generarNumero();
        this.saldo = saldo;
    }

    public void ingresar(float cantidad) {
        if (cantidad > 0) {
            this.saldo += cantidad;
        }
    }

    public void cargo(float cantidad) {
        if (cantidad > 0) {
            this.saldo -= cantidad;
        }
    }

    public void transferencia(CuentaCorriente destino, float cantidad) {
        this.cargo(cantidad);
        destino.ingresar(cantidad);
    }

    public String toString() {
        return String.format("Número de cta: %s Saldo: %.2f €", this.numero, this.saldo);
    }

    private String generarNumero() {
        long aleatorio;

        aleatorio = (long) (Math.random() * CANTIDAD_DE_NUMEROS) + PRIMER_NUMERO;
        return Long.toString(aleatorio);
    }




}
