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
            while (!nombre1.isEmpty()) {
                if (Character.isDigit(com1)) {
                    System.out.println("És enter");
                } else if (Character.isLetter(com1)) {
                    System.out.println("No és enter");
                } else if (Character.isLetter(com1) == false) {
                    System.out.println("No és enter");
                } else if (nombre1.length() > 2) { 
                char com2 = nombre1.charAt(2); 
                
                if (Character.isDigit(com2)) {
                        System.out.println("És enter");
                        }
                } 
                nombre1 = Entrada.readLine();
                if (!nombre1.isEmpty()) {
                    com = nombre1.charAt(0);
                    com1 = nombre1.charAt(1);
                } 
            }
            System.out.println("Adéu");
        } else {
            System.out.println("Adéu");
        }
    }
}
