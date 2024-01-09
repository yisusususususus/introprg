public class CodificaBasic {
        public static void main(String[] args){
                System.out.println("Text?");
                String text = Entrada.readLine();
                System.out.println("Quants?");
                int quants = Integer.parseInt(Entrada.readLine());
                        if (text.isBlank()) {
                                codifica(text, quants);
                        } else {
                                System.out.println("");
                        }
                        if (quants >= 0) {
                                codifica(text, quants);
                        } else {
                                System.out.println("No s'accepten números negatius");
                        }
        }
        
        public static void codifica(String text, int quants) {
                String abecedario = "abcdefghijklmnopqrstuvwxyz";
                for (int suma = abecedario.length()-1; suma <= 0; suma++) {
                        char letra = text.charAt(suma);
                        if (letra == suma) {
                        System.out.println(letra + quants);
                        } 
                
                }
        }
}
