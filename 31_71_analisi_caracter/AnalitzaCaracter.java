/*
 * Programa que analitza cada caracter depenent de la posicio que ha posat el client
 * el resultat seria l'analitzi del caracter
 */
public class AnalitzaCaracter {
    public static void main(String[] args) {
        System.out.println("Text?");
        String texto = Entrada.readLine();
        System.out.println("Posició?");
        int posicio = Integer.parseInt(Entrada.readLine());
                if (texto.length() > posicio && -texto.length() <= posicio) {
                char caracter = texto.charAt((posicio >= 0) ? posicio : texto.length() + posicio);
                if (Character.isLetter(caracter)) {
                System.out.println("'" + caracter + "' és una lletra");
                }
                if (Character.isDigit(caracter)) {
                System.out.println("'" + caracter + "' és un nombre");
                }
                if (!Character.isLetter(caracter) && !Character.isDigit(caracter)) {
                System.out.println("'" + caracter + "' és una altra cosa");
                }       
                } else {
                System.out.println("Fora de rang");
                }
    
    }
}
