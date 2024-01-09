/* programa que mostra quantes 'a's i 'e's té el text qui posa el client
* He fet dos moduls un per les lletres 'a's i 'e's i despres un recompte de totes les 'a's i 'e's que i ha
* el resultat seria el total de 'a's i 'e's que hi ha el text
*/
public class ComptaAiEs {
    public static void main(String[] args) {
        System.out.println("Introdueix un text");
        String entrada = Entrada.readLine();
        char lletra1 = 'a';
        char lletra2 = 'e';
        comptaLletra(entrada, 'a');
        comptaLletra(entrada, 'e');
        comparaOcurrencies(entrada, 'a', 'e');
    }
    public static void comptaLletra(String text, char lletra) {
        int comptador = 0;
        for (int i=0; i < text.length(); i++) {
            if (text.charAt(i) == lletra) {
                comptador += 1;
            }
        }
        System.out.println("Nombre de '" + lletra + "'s: " + comptador);
    }
    public static void comparaOcurrencies(String text, char lletra1, char lletra2) {
        int comptadorA = 0;
        int comptadorE = 0;
        for (int i=0; i < text.length(); i++) {
            if (text.charAt(i) == lletra1) {
                comptadorA += 1;
            } else if (text.charAt(i) == lletra2) {
                comptadorE += 1;
            }
        }
        if (comptadorA > comptadorE) {
            System.out.println("Hi ha més 'a's que 'e's");
        } else if (comptadorA < comptadorE) {
            System.out.println("Hi ha menys 'a's que 'e's");
        } else {
            System.out.println("Hi ha tantes 'a's com 'e's");
        }
    }
}
