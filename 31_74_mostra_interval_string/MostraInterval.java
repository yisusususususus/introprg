/*
 * Programa que et posa nomes les lletres entre comes
 * el resultat les lletres entre comes
 */
public class MostraInterval {
    public static void main(String[] args) {
        System.out.println("text?");
        String texto = Entrada.readLine();
        System.out.println("inici?");
        int inici = Integer.parseInt(Entrada.readLine());
        System.out.println("final?");
        int finall = Integer.parseInt(Entrada.readLine());
                if (inici < 0 && inici < finall) {
                        inici = 0;
                        for (int palabra = inici; palabra <= finall; palabra +=1) {
                        char posicion = texto.charAt(palabra);
                        System.out.println(posicion);
                        }
                }
                if (inici > 0 && inici < finall) {
                        for (int palabra = inici; palabra <= finall; palabra +=1) {
                        char posicion = texto.charAt(palabra);
                        System.out.println(posicion);
                        }
                }
                if (inici > finall && inici >= texto.length()-1) {
                        inici = texto.length()-1;
                        for (int palabra = inici; palabra >= finall; palabra -=1) {
                        char posicion = texto.charAt(palabra);
                        System.out.println(posicion);
                        }
                }
                if (inici >= texto.length() && inici > finall) {
                        for (int palabra = inici; palabra <= finall; palabra -=1) {
                        char posicion = texto.charAt(palabra);
                        System.out.println(posicion);
                        }
                }
    }
}
