/* Programa que em demana paraules
 * Però si dius dibuixa quadrat o dibuixa rectangle
 * et dibuixara un quadrat o rectangle
 * si no poses res et dira adeu
*/
public class LloroQuadrat {
    public static void main(String[] args) {
        lloro();
    }
    
    public static void lloro() {
        System.out.println("El lloro espera paraula:");
        String lloro = Entrada.readLine();
                while (!lloro.isBlank()) {
                        if (lloro.equals("dibuixa quadrat")) {
                        dibuixaQuadrat();
                        System.out.println("El lloro espera paraula:");
                        lloro = Entrada.readLine(); 
                        } else if (lloro.equals("dibuixa rectangle")) {
                        dibuixaRectangle();
                        System.out.println("El lloro espera paraula:");
                        lloro = Entrada.readLine(); 
                        } else {
                        System.out.println("El lloro repeteix: " + lloro);
                        System.out.println("El lloro espera paraula:");
                        lloro = Entrada.readLine(); 
                        }  
                } 
                System.out.println("Adéu");
    }
    
    public static void dibuixaQuadrat() {
                // dibuixa un quadrat
                for (int linia=1; linia <= 5; linia++) {
                        dibuixaLinia();
                }
                // dibuixa un salt de línia
                //System.out.println();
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
                        
    public static void dibuixaRectangle() {
                // dibuixa un rectangle
                for (int linia=1; linia <= 5; linia++) {
                        dibuixaLinia2();
                }
                // dibuixa un salt de línia
                //System.out.println();
    }
    
    public static void dibuixaLinia2() {
                        // dibuixa una línia
                        for (int columna=1; columna <= 10; columna++) {
                        // dibuixa un element de la línia
                        System.out.print(" X");
                        }
                        // dibuixa un salt de línia
                        System.out.println();
    }
                
}
