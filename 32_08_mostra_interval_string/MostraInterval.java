/*
 * Programa que et diu unes paraules depenent del rang que li posis
 * el resultat sera les paraules del rang indicat
 */
public class MostraInterval {
    public static void main(String[] args) {
        System.out.println("text?");
        String texto = Entrada.readLine();
        System.out.println("inici?");
        int inici = Integer.parseInt(Entrada.readLine());
        System.out.println("final?");
        int finall = Integer.parseInt(Entrada.readLine());
        mostraInterval(texto,inici,finall); 
    }
    
        public static void mostraInterval(String text, int ini, int fi) {   
                if (ini<0) {
                        ini=0;
                }
                if (ini>=text.length()) {
                        ini=(text.length()-1);
                }
                if (fi<0) {
                        fi=0;
                }
                if (fi>=text.length()) {
                        fi=(text.length()-1);
                }
                if (ini<fi) {
                        for (int i = ini; i <= fi; i++){
                        System.out.println(text.charAt(i));
                        }
                }
                if (ini>=fi) {
                        for (int i = ini; i >= fi; i--){
                        System.out.println(text.charAt(i));
                        }
                }
        }
}
