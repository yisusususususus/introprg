/*
 * Programa que et posa nomes les lletres entre comes
 * el resultat les lletres entre comes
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
                else if (inici>=texto.length()) {
                        inici=(texto.length()-1);
                }
                else if (finall<0) {
                        finall=0;
                }
                else if (inici>=texto.length()) {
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
