/*
 * Programa que em diu un triangle de lletres invertit del text que ha escrit el client
 * el resultat sera un triangle de lletres invertit que ha posat el client
 */
 public class TriangleLletresInvertit {
    public static void main(String[] args) {
        System.out.println("Text?");
        String text = Entrada.readLine();
                if (!text.isBlank()) {
                dibuixaTriangleInvertit(text);
                }
    }
                
        public static void dibuixaTriangleInvertit(String text) {
                for (int linia= text.length()-1; linia >= 0; linia--) {
                        dibuixaLiniaInvertida(text, linia);
                }
        }
               
        public static void dibuixaLiniaInvertida(String text, int linia) {               
        for (int columna=0; columna <= linia; columna++) {
                int lletra = linia - columna;
                 if (columna == 0) {
                System.out.print(text.charAt(lletra));
                } else {
                System.out.print(", " + text.charAt(lletra));
                }
        }
        System.out.println();
        }
}
