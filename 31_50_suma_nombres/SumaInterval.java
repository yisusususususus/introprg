/*
 * Programa que em diu la suma d'uns intervals
 * el resultat sera la suma d'uns intervals
 */
 public class SumaInterval {
    public static void main(String[] args) {
        System.out.println("primer?");
        int primer = Integer.parseInt(Entrada.readLine());
        System.out.println("segon?");
        int segon = Integer.parseInt(Entrada.readLine());
        int suma = 0;
        if (primer <= segon) {
                for (int numero = 0;
                     primer <= segon;
                     primer++) {
                     suma = suma + primer;
                     System.out.println(numero + " + " + primer + " = " + suma);
                     numero = suma; 
                }
        } else if (segon <= primer) {
                for (int numero = 0;
                     segon <= primer;
                     segon++) {
                     suma = suma + segon;
                     System.out.println(numero + " + " + segon + " = " + suma);
                     numero = suma; 
                }        
        }

}
}
