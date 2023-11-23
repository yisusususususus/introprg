/* Programa que dibuixa un quadrat de 5x5 */
public class Quadrats {
    public static void main(String[] args) {
        dibuixaQuadrats();
    }
    
    public static void dibuixaQuadrats() {
        //perque et demani quants quadrats vols
        System.out.println("Quants?");
        int quant = Integer.parseInt(Entrada.readLine());
        //bucle per quantes vegades vols que et faci el quadrat
        for (int vegades = 1; vegades <= quant; vegades++) {
                dibuixaQuadrat();
        }
    }
    
    public static void dibuixaQuadrat() {
                // dibuixa un quadrat
                for (int linia=1; linia <= 5; linia++) {
                        dibuixaLinia();
                }
                // dibuixa un salt de línia
                System.out.println();
    }
    
    public static void dibuixaLinia() {
                        // dibuixa una línia
                        for (int columna=1; columna <= 5; columna++) {
                        // dibuixa un element de la línia
                        System.out.print(" X");
                        }
                        // dibuixa un salt de línia
                        System.out.println();
    }
                
}
