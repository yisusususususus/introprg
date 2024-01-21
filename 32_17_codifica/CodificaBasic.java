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
                
                        if (text.isBlank()) {
                                System.out.println("");
                        } else if (quants >= 0) {
                                String codificacio = codifica(text, quants);
                                System.out.println(codificacio);
                        } else {
                                System.out.println("No s'accepten números negatius");
                        }
        }
        
        public static void codifica(String text, int quants) {
        
                String abecedario = "abcdefghijklmnopqrstuvwxyz";
                String codificacio = "";
                
                for (int i = 0; i < text.length(); i++) {
                        char letra = text.charAt(i);
                        int pos = abecedario.indexOf(letra);
                        if (pos != -1) {
                                int pos1 = pos + quants;
                                if (pos1 < abecedario.length()) {
                                        codificacio += abecedario.charAt(pos1);
                                } else {
                                        codificacio += abecedario.charAt(pos1 - abecedario.length());
                                }
                        } else {
                                codificacio += letra;
                        }
                
                }
                return codificacio;
        }
}
