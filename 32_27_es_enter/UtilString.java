/*
 * Programa que et separa el text depenent del rang que li has posat
 * el resultat sera el text separat per el rang que li has posat
 */
public class UtilString {
        
    public static String esEnter (String text2) {
        String inici = "";
        boolean lletra = false;
        boolean caracter = false;
        boolean correcte = false;
        int simbol = 0;
                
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
                
                return inici;       
        }                     
    }  
