import java.util.Scanner ;

// Crear un programa que calcule el coste del envio en funcion del total de la compra
// 1.Tenemos una variable totalCompra
// 2.Solicitamos el usuario el valor de su compra
// 3.Si la compra es mayor o igual a 50 envio es 0
// 4.Si la compra es menor de 50 los gastos son 4.95€
// 5.Mostrar por pantalla los gastos de envio segun totalCompra

public class Gastos{

    public static void main(String[] args) {

        float precio;
        Scanner entrada = new Scanner(System.in) ;

        System.out.printf("Dame el valor de la compra: ") ;
        precio = entrada.nextFloat() ;

        if (precio >= 50.0f) {
            System.out.printf("Los gastos de envío son: 0.0€\n") ;
        } else {
            System.out.println("Los gastos de envío son: 4.95€\n") ;
        }

        // OPERADOR TERNARIO 
        System.out.println((precio >= 50.0f)?"Los gastos de envío son: 0.0€":"Los gastos de envío son: 4.95€") ;

        entrada.close() ;
    }

}