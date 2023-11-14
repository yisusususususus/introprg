/*
 * Programa que et diu si el nombre es enter
 * el resultat sera si el nombre es enter
 */
public class EsEnter {
    public static void main(String[] args) {
        System.out.println("Introdueix texts (enter sol per finalitzar)");
        String nombre1 = Entrada.readLine();
                if (!nombre1.isEmpty()) {
                        String nombre = nombre1.strip();
                        char com = nombre1.charAt(0);
                        char com1 = nombre1.charAt(1);
                        while (((Character.isDigit(com1)==true || Character.isLetter(com1)==true) || (Character.isDigit(com)==true || Character.isLetter(com)==true) || (Character.isDigit(com)==false || Character.isLetter(com)==false)) && !nombre1.isEmpty()) {
                        if (Character.isDigit(com1)==true) {
                        System.out.println("És enter");
                        nombre1 = Entrada.readLine();
                        com = nombre1.charAt(0);
                        com1 = nombre1.charAt(1);
                        } 
                        else if (Character.isLetter(com1)==true) {
                        System.out.println("No és enter");
                        nombre1 = Entrada.readLine();
                        com = nombre1.charAt(0);
                        com1 = nombre1.charAt(1);
                        }
                        else if (Character.isLetter(com1)==false) {
                        System.out.println("No és enter");
                        nombre1 = Entrada.readLine();
                        com = nombre1.charAt(0);
                        com1 = nombre1.charAt(1);
                        }
                        }
                        System.out.println("Adéu");
                        
                        
                } 
                
                else {
                System.out.println("Adéu");
                }
                
    }
}
