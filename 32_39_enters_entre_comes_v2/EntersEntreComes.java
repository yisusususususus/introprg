/*
 * Programa que et diu enters entre comes
 * el resultat sera el numeros enters entre comes
 */
public class EntersEntreComes {
    public static void main(String[] args) {
        int[] numeros;
        numeros = new int[5];
        //numeros[0] = 1;
        //numeros[1] = 2;
        //numeros[2] = 3;
        //numeros[3] = 4;
        //numeros[4] = 5;
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Valor " + (i + 1) + "?");
            //System.out.println(numeros[i]);
        }
        
        System.out.print(numeros[0]);
        for (int i = 1; i < numeros.length; i++) {
            System.out.print(", " + numeros[i]);
        }
        System.out.println();
    }
}
