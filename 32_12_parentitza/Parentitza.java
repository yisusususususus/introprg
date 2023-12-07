/*
 * Programa que el text que posis el posa aquest text en parentesis
 * el resultat el text en parentesis
 */
public class Parentitza {
    public static void main(String[] args) {
        System.out.println("Text?");
        String texto = Entrada.readLine();
        if (!texto.isBlank()) {
                parentitza(texto);
        }
}
        public static void parentitza(String texto) {
                for (int suma = 0; suma < texto.length(); suma++) {
                char palabra = texto.charAt(suma);
                        if (Character.isLetter(palabra)) {
                        System.out.print("(" + palabra + ")");
                        } else {
                        System.out.print(palabra);
                        }
                }
        }
}
