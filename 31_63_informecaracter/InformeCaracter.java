/*
 * Aquest programa es per veure el informe del primer caracter d'una palabra
 * El resultat sera el informe d'un caracter
 */
public class InformeCaracter {
    public static void main(String[] args) {
        System.out.println("Caràcter?");
        String texto = Entrada.readLine();
        
        if (!texto.isBlank()){
                char primer = texto.charAt(0);
                System.out.println("Character.getName('"+primer+"'): " + Character.getName(primer));
                System.out.println("Character.isDigit('"+primer+"'): " + Character.isDigit(primer));
                System.out.println("Character.isJavaIdentifierStart('"+primer+"'): " + Character.isJavaIdentifierStart(primer));
                System.out.println("Character.isJavaIdentifierPart('"+primer+"'): " + Character.isJavaIdentifierPart(primer));
                System.out.println("Character.isLetter('"+primer+"'): " + Character.isLetter(primer));
                System.out.println("Character.isLowerCase('"+primer+"'): " + Character.isLowerCase(primer));
                System.out.println("Character.isUpperCase('"+primer+"'): " + Character.isUpperCase(primer));
                System.out.println("Character.isWhitespace('"+primer+"'): " + Character.isWhitespace(primer));
                System.out.println("Character.toLowerCase('"+primer+"'): " + Character.toLowerCase(primer));
                System.out.println("Character.toUpperCase('"+primer+"'): " + Character.toUpperCase(primer));
        } else {
                System.out.println("Caràcter buit");
        }
}
}
