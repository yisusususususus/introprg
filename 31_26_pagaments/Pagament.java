/*
 * Programa que diu el preu de que em costa una cosa i quant tinc que pagar
 * I al final em diu si en sobra, en falta o si ho tinc be el pagament
 */
public class Pagament {
    public static void main(String[] args) {
        System.out.println("Preu?");
        int preu = Integer.parseInt(Entrada.readLine());
        System.out.println("Paga?");
        int paga = Integer.parseInt(Entrada.readLine());
        if (preu < paga) {
            int resultat = paga - preu;
            System.out.println("Sobren " + resultat + "€");
        } else if (preu > paga) {
            int resultat = preu - paga;
            System.out.println("Falten " + resultat + "€");
        } else if (preu == paga) {
            System.out.println("No sobra ni falta res");
        } 
    }
}
