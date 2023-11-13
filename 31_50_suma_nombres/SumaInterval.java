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
        int valor = 0;
        if (primer <= segon) {
                for (int numero = primer; numero <= segon; numero++) {
                     suma = suma + numero;
                     System.out.println(valor + " + " + numero + " = " + suma); 
                     valor = suma;
                }
        } else if (segon <= primer) {
                for (int numero = segon; numero <= primer; numero++) {
                     suma = suma + numero;
                     System.out.println(valor + " + " + numero + " = " + suma);
                     valor = suma; 
                }        
        }
}
}

