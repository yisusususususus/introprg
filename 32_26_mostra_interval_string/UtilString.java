/*
 * Programa que et separa el text depenent del rang que li has posat
 * el resultat sera el text separat per el rang que li has posat
 */
public class UtilString {
        
    public static String intervalString (String texto, int inici, int finall) {
        String interval = "";
                if (inici<0) {
                        inici=0;
                }
                if (inici>=texto.length()) {
                        inici=(texto.length()-1);
                }
                if (finall<0) {
                        finall=0;
                }
                if (finall>=texto.length()) {
                        finall=(texto.length()-1);
                }
                if (inici<finall) {
                        for (int i = inici; i <= finall; i++){
                        interval = interval + texto.charAt(i);
                        }
                }
                if (inici>=finall) {
                        for (int i = inici; i >= finall; i--){
                        interval = interval + texto.charAt(i);
                        }
                }
                return interval;
    }
    
   
}
