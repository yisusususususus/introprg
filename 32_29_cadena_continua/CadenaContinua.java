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
                        String nom = Entrada.readLine();
                        
                        if (UtilString.esEnter(nom)) {
                        
                                int nombre = Integer.parseInt(nom);
                                System.out.print(UtilString.cadenaContinua(texto, nombre));
                                 
                         } else {
                                System.out.println("error");                      
                         }
                }
    }
}
