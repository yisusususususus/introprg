/*
 * Programa que et posa nomes les lletres entre comes
 * el resultat les lletres entre comes
 */
public class NomesLletres {
    public static void main(String[] args) {
        System.out.println("Text?");
        String texto = Entrada.readLine();
        if (!texto.isBlank()) {
        for (int suma = 0; suma < texto.length(); suma++) {
        char palabra = texto.charAt(suma);
                if (Character.isLetter(palabra) && texto.length()-2!=suma) {
                System.out.print(palabra + ", ");
                } 
                else if (Character.isLetter(palabra)) {
                System.out.print(palabra);
                }
        }
        }
    }
}
