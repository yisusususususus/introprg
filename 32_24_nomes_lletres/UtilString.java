/*
 * Programa que et separa les lletres entre comes
 * el resultat les lltres del text separades entre comes
 */
public class UtilString {
        
    public static String nomesLletres (String text) {
    
        String nomesLletres = "";
        for (char pos = 0; pos <= text.length()-1; pos++) {
                if (Character.isLetter(text.charAt(pos))) {
                                nomesLletres = nomesLletres + text.charAt(pos);
                        }
                }
                return nomesLletres;
    }
    
    public static String lletresSeparades (String nomesLletres) {
    
        String lletresSeparades = "";
        for (int pos = 0; pos < nomesLletres.length(); pos++){
                if (pos == 0){
                        lletresSeparades = lletresSeparades + nomesLletres.charAt(pos);
                } else {
                        lletresSeparades = lletresSeparades + ", " + nomesLletres.charAt(pos);
                }
        }
        return lletresSeparades;
       }   
}
