/*
* Programa que te dice on esta l'ascensor des de fora de l'ascensor
* el resultat seria que et diu on esta l'ascensor des de fora 
*/

public class UsaAscensor {
    public static void main(String[] args) {
        Ascensor ascensors = new Ascensor();
        System.out.println("L'ascensor creat des de fora està al pis " + ascensors.pis);
    }
}
