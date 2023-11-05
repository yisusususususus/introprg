/*
 * Programa que em diu la edat que té cada any desde que va neixer
 * el resultat sera la edat que té desde que va neixer
 */
 public class HistoricEdats {
    public static void main(String[] args) {
        System.out.println("El vostre nom?");
        String nom = Entrada.readLine();
        System.out.println("La vostra edat?");
        int edat = Integer.parseInt(Entrada.readLine());
        System.out.println("L'any actual?");
        int any = Integer.parseInt(Entrada.readLine());
        int suma = 0;
        int resta = 1;
        if (edat >= 0 && any == 2022 && !nom.isEmpty()) {
        if (edat >= 1) {
                suma = any - edat;
                System.out.println("El " + suma + " vau néixer");
        if (edat >= 2){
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
        } else {
                System.out.println("Entrada incorrecta");
        }
}
}
