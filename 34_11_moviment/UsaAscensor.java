/*
* Programa que te dice on esta l'ascensor des de fora de l'ascensor
* el resultat seria que et diu on esta l'ascensor des de fora 
*/

public class UsaAscensor {
    public static void main(String[] args) {
        Ascensor ascensor = new Ascensor();
        System.out.println("Pis inicial: " + ascensor.pis);
        System.out.println("Moviment inicial: " + ascensor.moviment);
        ascensor.moviment = "pujant";
        System.out.println("Moviment final: " + ascensor.moviment);
    }
}
