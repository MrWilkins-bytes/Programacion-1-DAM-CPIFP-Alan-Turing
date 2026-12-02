package clases;

public class MaquinaTragaperras {

    private static final int MINIMO = 1 ;
    private static final int MAXIMO = 3 ;
    private static final int PREMIO_UNO = 20 ;
    private static final int PREMIO_DOS = 5 ;
    
    private int saldo ;
    private int costeTirada ; // en euros

    /**
     * @param saldo
     */
    public MaquinaTragaperras(int saldo) {
        this.saldo = saldo ;
        this.costeTirada = 1 ;
    }

    /**
     * 
     * @return
     */
    public int getSaldo() {
        return this.saldo ;
    }

    /**
     * 
     * @param cantidad
     */
    public void incrementarSaldo(int cantidad) {
        this.saldo += cantidad ;
    }

    /**
     * @return
     */
    public boolean tieneSaldoSuficiente() {
        return this.saldo >= this.costeTirada ;
    }

    /**
     * @return
     */
    private int generaValorAleatorio() {
        return (int) (Math.random() * MAXIMO + MINIMO) ;
    }

    /**
     * Hace una tirada y muestra el resultado en pantalla
     */
    public void jugar() {
        
        // [a,b)
        // Math.random() * (b-a) + a
        // [2,5]
        // int valor = (int) (Match.random() * 3 + 2) ;

        // [a,b]
        // Math.random() * (b - a + 1 ) + a
        // [2,5]
        // int valor = (int) (Match.random() * 4 + 2) ;

        // (a,b]
        // (0,1) => * 6 => [0,5] => a + 1 => 


        int slot1 ;
        int slot2 ;
        int slot3 ;
        int premio = 0 ; 
        
        if (this.tieneSaldoSuficiente()){

            // Restamos al saldo el coste de la tirada
            // this.saldo = this.saldo - this.costeTirada ;
            this.saldo -= this.costeTirada ; 

            // Generamos la tirada aleatoriamente 
            slot1 = generaValorAleatorio() ; 
            slot2 = generaValorAleatorio() ; 
            slot3 = generaValorAleatorio() ;

            System.out.printf("[ %d | %d | %d ]\n", slot1, slot2, slot3) ;

            // 3 iguales => 20 €
            // 2 iguales => 5€
            // Comprobamos so hay precio 3 iguales
            if (slot1 == slot2 && slot1 == slot2) {
                premio = PREMIO_UNO ;
            } else if (slot1 == slot2 || slot1 == slot3 || slot2 == slot3) {
                premio = PREMIO_DOS ; 
            }  
            
            this.saldo += premio ;
            System.out.printf("Has ganado: %d\n", premio) ;
        }
    }
}
