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
                        System.out.println(texto.charAt(i));
                        }
                }
                if (inici>=finall) {
                        for (int i = inici; i >= finall; i--){
                        System.out.println(texto.charAt(i));
                        }
                }
    }
}
