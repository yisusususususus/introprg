/*
 * Programa que et posa els numeros de vocals que hi ha en frase
 * el resultat sera les vocals que hi ha en una frase
 */
public class ComptaVocals {
    public static void main(String[] args) {
        System.out.println("Text?");
        String texto = Entrada.readLine();
                if (!texto.isBlank()) {
                int cuenta = 0;
                String vocal = "aeiouàéèíïóòúüAEIOUÀÉÈÍÏÓÒÚÜ";
                for (int pos = 0; pos < texto.length(); pos++) {
                        char letra = texto.charAt(pos);
                        if (vocal.indexOf(letra) != -1) {
                        cuenta++;
                        } else {
                        System.out.print("");
                        }
                }
                        System.out.println(cuenta);
                } else {
                System.out.println("0");
                }
    }
}
