/*
* Programa que te dice en que plantas del ascensor 
* declaramos un pis que sera la declaracion del ascensor y eso es lo que se mostrara en pantalla
*/

public class Ascensor {
    int pis = -1;                // vides disponibles del gat Renat
    public static void main(String[] args) {
        Ascensor renat;           // declarem la referència al gat
        renat = new Ascensor();   // creem la instància del gat Renat.
        System.out.println("L'ascensor està a la planta " + renat.pis);
    }
}
