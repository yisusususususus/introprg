/*
 * Programa que li pregunta al client quants fill te
 * el resultat depen dels fills qui tingui el client
 */
public class Fills {
    public static void main(String[] args) {
        System.out.println("Quants fills tens?");
        int fill = Integer.parseInt(Entrada.readLine());
        if (fill < 0) {
            System.out.println("No pots tenir menys de 0 fills!");
        } else if (fill == 0) {
            System.out.println("Tot el que t'has estalviat en bolquers!");
        } else if (fill == 1) {
            System.out.println("Compte de no mimar-lo massa!");
        } else if (fill >= 1 && fill <= 4 ) {
            System.out.println("No t'avorreixes a casa, eh?");
        } else if (fill > 4) {
            System.out.println("Tu sí fas país!");
        }
    }
}
