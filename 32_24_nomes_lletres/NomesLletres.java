/*
 * Programa que et separa el text que has escrit entre comes 
 * et manda a un altra programa que fa la separacio de les lletres i despres t'la posa entre comes
 *el resultat seria el text separat entre comes
 */
public class NomesLletres{
    public static void main(String[] args) {
        System.out.println("Text?");
        String text = Entrada.readLine();
        String nomesLletres = UtilString.nomesLletres(text);
        String separades = UtilString.lletresSeparades(nomesLletres);
        System.out.println(separades);
    }
}
