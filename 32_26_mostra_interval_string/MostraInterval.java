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
        String interval = UtilString.intervalString(texto,inici,finall);
        System.out.println(interval);     
    }
}
