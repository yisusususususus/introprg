/*
 * Programa que et diu si es enter o no es enter
 * el resultat sera si es enter o no es enter
 */
public class UtilString {
        
    public static boolean esEnter (int text3) {
    
        boolean esEnter= true;
        String text2 = Integer.toString(text3);
        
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
                System.out.println("");
                return true;
       } else {
                System.out.println("error");
                return false;
       }
       }                 
}  
