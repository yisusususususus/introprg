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
        analitzaCaracter(caracter);
        } else {
        System.out.println("Fora de rang");
        }
}       
        
        public static void analitzaCaracter(char n) {       
        
                if (Character.isLetter(n)) {
                System.out.println("'" + n + "' és una lletra");
                }
                if (Character.isDigit(n)) {
                System.out.println("'" + n + "' és un nombre");
                }
                if (!Character.isLetter(n) && !Character.isDigit(n)) {
                System.out.println("'" + n + "' és una altra cosa");
                }       
        } 
    
}

