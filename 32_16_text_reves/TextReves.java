/*
 * Programa que et posa nomes les lletres entre comes pero l'inreves
 * el resultat les lletres entre comes pero el text a l'inreves
 */
public class TextReves {
    public static void main(String[] args) {
        System.out.println("Text?");
        String texto = Entrada.readLine();
                mostraReves (texto);
        }
        
        public static void mostraReves(String texto) {
                for (int pos = texto.length()-1; pos >= 0; pos--) {
                        if (pos==0){
                                System.out.print(texto.charAt(pos));
                        } else {
                                System.out.print(texto.charAt(pos) + ", ");
                        }      
                }
                        System.out.println("");
        }
}
