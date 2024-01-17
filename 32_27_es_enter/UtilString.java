/*
 * Programa que et separa el text depenent del rang que li has posat
 * el resultat sera el text separat per el rang que li has posat
 */
public class UtilString {
        
    public static boolean esEnter (String text2) {
        
        String text3 = text2.strip();
        boolean lletra = false;
        boolean caracter = false;
        boolean correcte = false;
        int simbol = 0;
        
             
            for (int i =0; i < text3.length() ; i++) {
                char letra = text3.charAt(i);
                if (Character.isLetter(letra)) { 
                    lletra = true; 
                }
                else if (letra == '+' || letra == '-') {       
                        simbol +=  1;
                        if (simbol > 1) {
                            caracter = true;    
                        }
                }
                else if (Character.isDigit(letra)){
                correcte = true;
                }                
                }  
             if (caracter || lletra || !correcte || text3.isEmpty()) {
                System.out.println ("No és enter");
                return false;
             } else {
                System.out.println ("És enter");
                return true;
             }
                      
        }                     
    }  
