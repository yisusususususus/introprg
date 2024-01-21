/*
* Programa que codifica el text que posa el client
* El resultat sera el text codificat
*/
public class CodificaBasic {
        public static void main(String[] args){
        
                System.out.println("Text?");
                String text = Entrada.readLine();
                System.out.println("Quants?");
                int quants = Integer.parseInt(Entrada.readLine());
                
                        if (!text.isBlank()) {
                                codifica(text, quants);
                        }
                        
        }
        
        public static void codifica(String text, int quants) {
        
                char lletres;
                String codificacio = "";
                
                if (quants > 0) {
                        for (int i = 0; i < text.length(); i++) {
                                lletres = text.charAt(i);
                                if (lletres >= 'a' && lletres <= 'z') {
                                        for (int a = 1; a <= quants; a++) {
                                                lletres = ((char)(lletres + 1));
                                                if (lletres > 'z') {
                                                        lletres = 'a';
                                                }
                                        }
                                        codificacio = codificacio + lletres;
                                } else {
                                        codificacio = codificacio + lletres;
                                }
                        }
                        System.out.println(codificacio);
                } else {
                        System.out.println(text);
                }
        }
}
