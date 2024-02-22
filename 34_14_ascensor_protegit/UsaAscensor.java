/*
* Programa que te dice on esta l'ascensor des de fora de l'ascensor
* el resultat seria que et diu on esta l'ascensor des de fora 
*/

public class UsaAscensor {
        /* XXX */
        public static void main(String[] args) {
         Ascensor ascensor = new Ascensor();
         System.out.println("Pis inicial: " + ascensor.getPis());
         System.out.println("Moviment inicial: " + ascensor.getMoviment());
         ascensor.setPis(Integer.parseInt(args[0]));
         ascensor.setMoviment(args[1]);
         System.out.println("Pis final: " + ascensor.getPis());
         System.out.println("Moviment final: " + ascensor.getMoviment());
        }
}
