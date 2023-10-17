/*
 * Programa que que fa el rol de ascensor a un volen anar (planta baixa, primer pis i segon pis)
 * el resultat sera on volen, si volen pujar o baixar de la planta on estem
 */
public class Ascensor {
    public static void main(String[] args) {
        System.out.println("pis?");
        String pis = Entrada.readLine();
        System.out.println("botó?");
        String boto = Entrada.readLine();
        if (pis.equals("planta baixa") && boto.equals("pujar un")) {
                System.out.println("primer pis");
        } else if (pis.equals("planta baixa") && boto.equals("pujar dos")) {
            System.out.println("segon pis");
        } else if (pis.equals("primer pis") && boto.equals("pujar un")) { 
                System.out.println("segon pis");
        } else if (pis.equals("primer pis") && boto.equals("baixar un")) {
            System.out.println("planta baixa");
        } else if (pis.equals("segon pis") && boto.equals("baixar un")) {
            System.out.println("primer pis");
        } else if (pis.equals("segon pis") && boto.equals("baixar dos")) {
            System.out.println("planta baixa");
        } else {
             System.out.println("error");   
        }
    }
}
