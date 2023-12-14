/*
 * Programa que em diu un un triangle del numero que li ha dit el client
 * el resultat sera un triangle del numero creixent que ha posat el client
 */
 public class TriangleLletres {
    public static void main(String[] args) {
        System.out.println("Text?");
        String text = Entrada.readLine();
                if (!text.isBlank()) {
                        dibuixaTriangle(text);
                }
    }                
        public static void dibuixaTriangle(String text) {
                for (int linia=0; linia <= text.length()-1; linia++) {
                        dibuixaLinia(text, linia);
                }
        }               
        public static void dibuixaLinia(String text, int linia) {               
        for (int columna=0; columna <= linia; columna++) {
                if (columna == 0) {
                        System.out.print(text.charAt(columna));
                } else {
                        System.out.print(", " + text.charAt(columna));
                }
        }
        System.out.println();
        }
}
