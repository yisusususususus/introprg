/*
 * Programa que et posa nomes les lletres entre comes
 * el resultat les lletres entre comes
 */
public class NomesLletres {
    public static void main(String[] args) {
        System.out.println("Text?");
        String texto = Entrada.readLine();
        String texto2 = texto.replaceAll("!}?)", "");
        if (!texto2.isBlank()) {
        for (int suma = 0; suma < texto2.length(); suma++) {
        char palabra = texto2.charAt(suma);
                if (Character.isLetter(palabra) && texto2.length()-1!=suma) {
                System.out.print(palabra + ", ");
                }
                else if (Character.isLetter(palabra)) {
                System.out.print(palabra);
                }  
        }
        }
    }
}
