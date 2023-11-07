/*
 * Programa que demostra diferents manipulacions amb Strings
 */
public class ManipulaString {
    public static void main(String[] args){
        System.out.println("Paraula?");
        String paraula = Entrada.readLine();
        if (paraula.length() > 1) {
        // Mostra la longitud de la paraula (quantes lletres conté)
        System.out.println("La longitud és " + paraula.length());
        
        // Mostra la segona lletra de la paraula
        System.out.println("La segona lletra és '" + paraula.charAt(1)+"'");

        // Mostra la darrera lletra de la paraula
        System.out.println("La darrera lletra és '" + paraula.charAt(paraula.length() - 1)+"'");
        
        // Mostra la penúltima lletra de la paraula
        System.out.println("La penúltima lletra és '" + paraula.charAt(paraula.length() -2)+"'");

        // Mostra la paraula amb totes les lletres en majúscules
        System.out.println("La paraula en majúscules és \"" + paraula.toUpperCase()+"\"");

        // Una composició formada per la primera lletra de la paraula en
        // majúscules, seguida de les següents tres lletres en minúscules. Per
        // exemple, si la paraula és «nEkAnE», resultatà en «Neka».
        char primer = paraula.charAt(0);
        char segon = paraula.charAt(1);
        char tercer = paraula.charAt(2);
        char quart = paraula.charAt(3);
        System.out.println("La composició de quatre primeres és \"" + Character.toUpperCase(primer) + Character.toLowerCase(segon) + Character.toLowerCase(tercer) + Character.toLowerCase(quart)+"\"");

        // Mostra una composició formada per la darrera lletra de la paraula,
        // seguida de les tres primeres. (ex. si la paraula és «Nekane»
        // mostrarà «eNek»)
        System.out.println("La composició de quatre és \"" + paraula.charAt(paraula.length() - 1) + paraula.charAt(0) + paraula.charAt(1) + paraula.charAt(2)+"\"");

        // Com en el cas anterior però ara corregint les majúscules i
        // minúscules de manera que la primera sigui majúscules i la resta en
        // minúscules.  (ex. si la paraula és «Nekane» mostrarà «Enek»)
        char quint = paraula.charAt(paraula.length() - 1);
        System.out.println("La composició de quatre corregint majúscules és \"" + Character.toUpperCase(quint) + Character.toLowerCase(primer) + Character.toLowerCase(segon) + Character.toLowerCase(tercer)+"\"");
        } else {
        System.out.println("La longitud és " + paraula.length());
        System.out.println("La darrera lletra és '" + paraula.charAt(0)+"'");
        System.out.println("La paraula en majúscules és \"" + paraula.toUpperCase()+"\"");
        
        }
    }
}
