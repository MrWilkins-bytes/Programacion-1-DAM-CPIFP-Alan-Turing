package Ejercicio06.clases;

public class Producto {
    
    private static final int STOCK_INCIAL = 0;

    private String nombre;
    private float precio;
    private int stock;

    public Producto(String nombre, float precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = STOCK_INCIAL;
    }

    public void mostrarInformacion() {
        System.out.printf("%s - Precio: %.2f € - Strock: %d", nombre, precio, stock);
    }

    public void reponer(int unidades) {
        if (unidades <= 0) {
            System.out.println("No se puede reponer una cantidad negativa.");
        } else {
            this.stock += unidades;
        }
    }

    public void vender(int unidades) {
        float importe;

        if (unidades <= 0) {
            System.out.println("No se puede vender una cantidad negativa.");
        } else if (unidades > this.stock) {
            System.out.printf("No se pueden vender %d unidades de %s: stock insuficiente.\n", unidades, this.nombre);
        } else {
            this.stock -= unidades;
            importe = unidades * this.precio;
            System.out.printf("Venta de %d unidades de %s. Importe: %.2f €\n", unidades, this.nombre, importe);
        }
    }

    public void cambiarPrecio(float precio) {
        if (precio <= 0) {
            System.out.println("No se puede fija run precio negativo.");
        } else {
            this.precio = precio;
        }
    }
}
