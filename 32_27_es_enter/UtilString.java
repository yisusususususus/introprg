/*
 * Programa que et separa el text depenent del rang que li has posat
 * el resultat sera el text separat per el rang que li has posat
 */
public class UtilString {
        
    public static boolean esEnter (String text2) {
       /* 
        String text3 = text2.strip();
        boolean lletra = false;
        boolean caracter = false;
        boolean correcte = false;
        int simbol = 0;
        */
        boolean esEnter= true;
        
        if (text2.isEmpty()){
                return false;
        }else{
             
            for (int i =0; i < text2.length() ; i++) {
                char letra = text2.charAt(i);
                if ((!Character.isDigit(letra)) && letra != '-' && letra != '+' ) { 
                    esEnter = false;
                    break; 
                }
                else if (text2.length()>1 && i<text2.length()-1){
                        char elOtro = text2.charAt(i+1);
                        if (elOtro == '+' || elOtro == '-'){
                                esEnter = false;
                                break;
                        }
                }else{  
                        break;
                }
                             
                }  
               }
               if (esEnter){
                System.out.println("És enter");
                return true;
               }else{
                System.out.println("No és enter");
                return false;
                }
               }                 
    }  
