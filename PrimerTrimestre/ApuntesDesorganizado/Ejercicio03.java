import java.util.Scanner ;
public class Ejercicio03 {

    public static void main(String[] args) {

        int opcion ;
        float base ;
        float altura;
        Scanner entrada = new Scanner(System.in) ;

        System.out.println("---Menú de cálculo de çareas---") ;
        System.out.println("1. Cuadrado") ;
        System.out.println("2. Rectángulo") ;
        System.out.println("---Menú de cálculo de çareas---") ;
        System.out.print("---Menú de cálculo de çareas---") ;

        opcion = entrada.nextInt() ;

        switch(option) {

            // Área del cuadrado, rectángulo y triángulo
            case 1 -> {
                System.out.print("Introduce el lado del cuadrado: ") ;
                base = entrada.nextFloat() ;
                System.out.printf("El área del cuadrado es: %.2f\n", base * base) ;
            }
            case 2 -> {
                System.out.print("Introduce la base del rectángulo") ;
                base = entrada.nextFloat() ;
                System.out.print("Introduce la altura del rectángulo") ;
                altura = entrada.nextFloat() ;
                System.out.printf("El área del rectángulo es: %.2f\n", base * altura) ;
            }
            case 3 -> {
                System.out.print("Introduce la base del triángulo") ;
                base = entrada.nextFloat() ;
                System.out.print("Introduce la altura del triángulo") ;
                altura = entrada.nextFloat() ;
                System.out.printf("El área del rectángulo es: %.2f\n", (base * altura) / 2) ;
            }
            default -> 
                System.out.println("**ERROR: opción de menú incorrecta.\nIntroduce valor entre 1 y 3.") ;
        }
        entrada.close() ;
    }
}