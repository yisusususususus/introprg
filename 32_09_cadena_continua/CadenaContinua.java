/*
 * Programa que et diu un text depenent de les vegades que volguis
 * el resultat sera el text depenent del nombre que li posis
 */
public class CadenaContinua {
    public static void main(String[] args) {
        System.out.println("Text?");
        String texto = Entrada.readLine();
                if (texto.isBlank() && texto.isEmpty()) {
                        System.out.println("error");
                } else {
                System.out.println("Nombre?");
                int nombre = Integer.parseInt(Entrada.readLine());
                mostraCadenaContinua(texto,nombre);
                }         
    }
    
    public static void mostraCadenaContinua(String text, int longitud) {           
                        for (int i = 0; i <= longitud-1; i++) {
                        char letra = text.charAt(i % text.length());
                        System.out.print(letra);
                        }                        
    }
        
}
