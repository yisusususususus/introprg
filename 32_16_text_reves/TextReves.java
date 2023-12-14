/*
 * Programa que et posa nomes les lletres entre comes
 * el resultat les lletres entre comes
 */
public class TextReves {
    public static void main(String[] args) {
        System.out.println("Text?");
        String texto = Entrada.readLine();
        
                for (int pos = texto.length()-1; pos <= 0; pos--) {
                
                        
                                if (texto.length() == pos){
                                System.out.print(texto.charAt(pos));
                                } else {
                                System.out.print(texto.charAt(pos) + ", ");
                                }
                           
                }
                
                System.out.println("");
    }
}
