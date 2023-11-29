/* Programa que dibuixa un quadrat*/
public class Quadrat {
    public static void main(String[] args) {
        int quadrat = Integer.parseInt(args[0]);
        char lletra = args[1].charAt(0);
        dibuixaQuadrat(quadrat, lletra);
    }
    
    public static void dibuixaQuadrat(int n, char i) {
                // dibuixa un quadrat
                for (int linia=1; linia <= n; linia++) {
                        dibuixaLinia(n, i);
                }
                // dibuixa un salt de línia
                System.out.println();
    }
    
    public static void dibuixaLinia(int n, char i) {
                // dibuixa una línia
                for (int columna=1; columna <= n; columna++) {
                        // dibuixa un element de la línia
                        System.out.print(" " + i);
                }
                // dibuixa un salt de línia
                System.out.println();
    }
               
}
