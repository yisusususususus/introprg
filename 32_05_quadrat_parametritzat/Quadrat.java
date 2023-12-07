/* Programa que dibuixa un quadrat
 * Esta fet amb un modul que ens rediregueix al programa que dibuixaria un quadrat
 * resultat seria el dibuix d'un quadrat
*/
public class Quadrat {
    public static void main(String[] args) {
        int quadrat = Integer.parseInt(args[0]);
        dibuixaQuadrat(quadrat);
    }
    
    public static void dibuixaQuadrat(int n) {
                // dibuixa un quadrat
                for (int linia=1; linia <= n; linia++) {
                // dibuixa una línia
                        for (int columna=1; columna <= n; columna++) {
                        // dibuixa un element de la línia
                        System.out.print(" X");
                        }
                        // dibuixa un salt de línia
                        System.out.println();
                }
                // dibuixa un salt de línia
                System.out.println();
        }
}

