/*
 * Programa que et demana una lletra i tens que posar en el text la lletra que et demanan
 * El resultat seria si tens la lletra que et demanan doncs et demana un altre
 */
public class ConteDarrer {
    public static void main(String[] args){
        System.out.println("Introdueix texts (enter sol per finalitzar)");
        String texto = Entrada.readLine();
        boolean conte = true;
        
        
        if (!texto.isBlank()) {
                texto= texto.toLowerCase();
                char ultima = texto.charAt(texto.length()-1);
                while (conte) {
                        System.out.println("bé");
                        texto = Entrada.readLine(); 
                        texto= texto.toLowerCase();              
                
                        for (int i = 0; i < texto.length(); i++) {
                                if (texto.charAt(i) == ultima) {
                                        conte = true;
                                        ultima = texto.charAt(texto.length()-1);
                                        break;
                                }else {
                                        conte = false;
                                        
                                }
                        }       
                  
                }
                System.out.println("Adéu");
        }
        else{
                System.out.println("Adéu");
        }
        
        }
}

