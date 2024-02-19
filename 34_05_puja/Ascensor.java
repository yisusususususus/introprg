/*
* Programa que te dice en que plantas del ascensor tanto al inicio como al final del programa
* declaramos un pis que sera la declaracion del ascensor
*haremos un modulo para subir de piso y nos mostrara en pantalla el inicio y final del resultado
*/

public class Ascensor {
    int pis = -1; 
    public static void puja(Ascensor ascensor) {
           // creem la instància del gat Renat.
        ascensor.pis = ascensor.pis + 1;
    }
    public static void main(String[] args){
        Ascensor ascensor;           // declarem la referència al gat
        ascensor = new Ascensor();
        
        System.out.println("L'ascensor inicialment està a la planta " + ascensor.pis);
        puja(ascensor);
        System.out.println("L'ascensor finalment està a la planta " + ascensor.pis);
    }
}
