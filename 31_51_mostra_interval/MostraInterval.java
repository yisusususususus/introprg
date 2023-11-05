/*
 * Programa que em diu la mostra de intervals dins d'un rang d'inici a final
 * el resultat sera la mostra d'uns intervals
 */
 public class MostraInterval {
    public static void main(String[] args) {
        System.out.println("inici?");
        int inici = Integer.parseInt(Entrada.readLine());
        System.out.println("final?");
        int segon = Integer.parseInt(Entrada.readLine());
        if (inici <= segon) {
                for (int numero = 0;
                     inici <= segon;
                     inici++) {
                     System.out.println(inici);
                     numero = inici; 
                }
        } else if (inici >= segon) {
                for (int numero = 0;
                     inici >= segon;
                     inici--) {
                     System.out.println(inici);
                     numero = inici; 
                }         
        }

}
}
