/*
 * Programa que et posa les vocals en majuscules
 * el resultat sera les vocals de les majuscules
 */
public class VocalsMajuscules {
    public static void main(String[] args) {
        System.out.println("Text?");
        String texto = Entrada.readLine();
                if (!texto.isBlank()) {
                        majusculitzaVocals(texto);
                } else {
                System.out.println("");
                }
}
        public static void majusculitzaVocals(String texto) {
                for (int pos = 0; pos < texto.length(); pos++) {
                        char letra = texto.charAt(pos);
                        char minuscula = Character.toLowerCase(letra);
                        if (minuscula == 'a' || minuscula == 'e' || minuscula == 'i' || minuscula == 'o' || minuscula == 'u') {
                        System.out.print(Character.toUpperCase(letra));
                        } else {
                        System.out.print(Character.toLowerCase(letra));
                        }
                }
        } 
}

