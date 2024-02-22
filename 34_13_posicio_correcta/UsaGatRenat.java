 /*
 * Programa que et diu la vides del gat renat y tambe la seva posicio inicial i final
 * El resultat sera les vides que te i la seva posicio
 */
 public class UsaGatRenat {
     public static void main(String[] args) {
         GatRenat renat = new GatRenat();
         System.out.println("Vides inicials: " + renat.getVides());
         System.out.println("Posició inicial: " + renat.getPosicio());
         System.out.println("Introdueix nova posició:");
         renat.setPosicio(Entrada.readLine());
         System.out.println("Posició final: " + renat.getPosicio());
     }
 }
