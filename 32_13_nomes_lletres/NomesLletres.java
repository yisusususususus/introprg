/*
 * Programa que et posa nomes les lletres entre comes
 * el resultat les lletres entre comes
 */
public class NomesLletres {
    public static void main(String[] args) {
    
        System.out.println("Text?");
        String texto = Entrada.readLine();
        String texto2 = texto.replaceAll("[!)'?}]", "");
        filtraLletres(texto2);
}
        public static void filtraLletres(String texto2) {
        
                for (char pos = 0; pos <= texto2.length()-1; pos++) {
                        if (Character.isLetter(texto2.charAt(pos))==true) {
                                if (texto2.length()-1 == pos){
                                System.out.print(texto2.charAt(pos));
                                } else {
                                System.out.print(texto2.charAt(pos) + ", ");
                                }
                        }   
                }
                
                System.out.println("");
        }
}
