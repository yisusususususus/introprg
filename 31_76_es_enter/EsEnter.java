/*
 * Programa que et diu si el nombre es enter
 * el resultat sera si el nombre es enter
 */
public class EsEnter {
    public static void main(String[] args) {
        System.out.println("Introdueix texts (enter sol per finalitzar)");
        String text = Entrada.readLine();
        boolean correcte = false;
        boolean caracter = false;
        boolean lletra = false;
        int simbol = 0;
        while (!text.isEmpty() && !text.isBlank()) {
            String text2 = text.strip();         
            for (int i =0; i < text2.length(); i++) {
                char letra = text2.charAt(i);
                if (Character.isLetter(letra)) { 
                    lletra = true; 
                }
                else if (letra == '+' || letra == '-') {       
                        simbol +=  1;
                        if (simbol > 1) {
                            caracter = true;    
                        }
                    }
                else if (text2.isBlank()) {
                    correcte = false;
                }
                else {
                correcte = true;
                }                
                }  
             if (caracter == true) {
                System.out.println ("No és enter");
             } else if (lletra == true) {
                System.out.println ("No és enter");
             } else if (correcte == false) {
                System.out.println ("No és enter");
             } else {
                System.out.println ("És enter");
                }
             text = Entrada.readLine();
             caracter = false;
             lletra = false;
             correcte = false;             
        }                   
        System.out.println("Adéu");  
    }
}
