/*
 * Programa que em diu la suma d'uns intervals
 * el resultat sera la suma d'uns intervals
 */
 public class HistoricsEdats {
    public static void main(String[] args) {
        System.out.println("El vostre nom?");
        String nom = Entrada.readLine();
        System.out.println("La vostra edat?");
        int edat = Integer.parseInt(Entrada.readLine());
        System.out.println("L'any actual?");
        int any = Integer.parseInt(Entrada.readLine());
        int suma = 0;
        int resta = 1;
        if (edat >= 1) {
                suma = any - edat;
                System.out.println("El " + suma + " vau néixer");
        if (edat >= 1){
                suma++;
                System.out.println("El " + suma + " teníeu " + resta + " any");
        }
                for (int numero = 2;
                     numero < edat;) {
                     suma++; 
                     System.out.println("El " + suma + " teníeu " + numero + " anys");
                     numero++; 
                }
                System.out.println("Adéu " + nom);
        } else {
                System.out.println("Adéu " + nom);
          }

}
}
