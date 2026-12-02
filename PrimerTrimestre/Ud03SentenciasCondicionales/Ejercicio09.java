import java.util.Scanner;

public class Ejercicio09 {

    public static void main(String[] args) {
        
        int mes;
        int dia;
        String signo;
        boolean fechaValida;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Este programa te dirá cuál es tu horóscopo.");
        System.out.print("Introduce el número del mes en que nació (1-12): ");
        mes = teclado.nextInt();
        System.out.print("Ahora introduce el día: ");
        dia = teclado.nextInt();

        fechaValida = true;
        signo = "";

        switch (mes) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                if (dia < 1 || dia > 31) {
                    fechaValida = false;
                }           
                break;
            
            case 4:
            case 6:
            case 9:
            case 11:
                if (dia < 1 || dia > 30) {
                    fechaValida = false;
                }
                break;
            
            case 2:
                if (dia < 1 || dia > 29 ) {
                    fechaValida = false;
                }
                break;
        
            default:
                fechaValida = false;
                break;
        }

        if (!fechaValida) {
            System.out.println("La fecha introducida no es correcta.");
        } else {
            switch (mes) {
                case 1:
                    if (dia <= 19) {
                    signo = "capricornio";
                } else {
                    signo = "acuario";
                }
                break;

                case 2:
                if (dia <= 18) {
                    signo = "acuario";
                } else {
                    signo = "piscis";
                }
                break;

                case 3:
                if (dia <= 20) {
                    signo = "piscis";
                } else {
                    signo = "aries";
                }
                break;

                case 4:
                if (dia <= 19) {
                    signo = "aries";
                } else {
                    signo = "tauro";
                }
                break;

                case 5:
                if (dia <= 20) {
                    signo = "tauro";
                } else {
                    signo = "géminis";
                }
                break;

                case 6:
                if (dia <= 20) {
                    signo = "géminis";
                } else {
                    signo = "cáncer";
                }
                break;

                case 7:
                if (dia <= 22) {
                    signo = "cáncer";
                } else {
                    signo = "leo";
                }
                break;

                case 8:
                if (dia <= 22) {
                    signo = "leo";
                } else {
                    signo = "virgo";
                }
                break;

                case 9:
                if (dia <= 22) {
                    signo = "virgo";
                } else {
                    signo = "libra";
                }
                break;

                case 10:
                if (dia <= 22) {
                    signo = "libra";
                } else {
                    signo = "escorpio";
                }
                break;

                case 11:
                if (dia <= 21) {
                    signo = "escorpio";
                } else {
                    signo = "sagitario";
                }
                break;

                case 12:
                if (dia <= 21) {
                    signo = "sagitario";
                } else {
                    signo = "capricornio";
                }
                break;

                default:
                break;
            }
            System.out.printf("Su horóscopo es %s.\n", signo);
        }
        teclado.close();
    }

}