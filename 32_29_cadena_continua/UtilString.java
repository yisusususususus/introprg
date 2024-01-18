/*
 * Programa que et diu un text depenent de les vegades que volguis
 * el resultat sera el text depenent del nombre que li posis
 */
public class UtilString {
        
    public static boolean esEnter (String text2) {
    
        boolean esEnter= true;
        
        if (text2.isEmpty()){
                return false;
        } else {
             
            for (int i = 0; i < text2.length() ; i++) {
                char letra = text2.charAt(i);
                if ((!Character.isDigit(letra)) && letra != '-' && letra != '+' ) { 
                    esEnter = false;
                    break; 
                } else if (text2.length() > 1 && i < text2.length()-1) {
                        char caracter = text2.charAt(i+1);
                        if (caracter == '+' || caracter == '-'){
                                esEnter = false;
                                break;
                        }
                } else {  
                        break;
                }
                             
            }  
       }
       if (esEnter){
                
                return true;
       } else {
                
                return false;
       }
       } 
       
       public static String cadenaContinua(String texto, int nombre) {
        String cadena = "";
           for (int i = 0; i <= nombre-1; i++) {                                        
                char letra = texto.charAt(i % texto.length());
                cadena = cadena +letra;   
           }
           return cadena;
           }        
}  
