/*
 * Programa que et diu un text depenent de les vegades que volguis
 * el resultat sera el text depenent del nombre que li posis
 */
public class CadenaContinua {
    public static void main(String[] args) {
    
        System.out.println("Text?");
        String texto = Entrada.readLine();
        
                if (texto.isBlank() && texto.isEmpty() && Character.isLetter(texto.charAt(0))) {
                        System.out.println("error");
                } else {
                        
                        System.out.println("Nombre?");
                        int nombre = Integer.parseInt(Entrada.readLine());
                                for (int i = 0; i <= nombre-1; i++) {
                                char letra = texto.charAt(i % texto.length());
                                System.out.print(letra);
                                }                        
                }
        
    }
}
