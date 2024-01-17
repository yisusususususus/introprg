/*
 * Programa que et diu si el nombre es enter
 * el resultat sera si el nombre es enter
 */
public class EsEnter {
    public static void main(String[] args) {
        System.out.println("Introdueix texts (enter sol per finalitzar)");
        String text = Entrada.readLine();
        
        text = text.strip();
        
        while (!text.isEmpty() && !text.isBlank()){
                if (!text.isEmpty() && !text.isBlank()){
                        UtilString.esEnter(text);
                        text = Entrada.readLine();
                        text = text.strip();
                 }else {
                        
                 }
                text = Entrada.readLine();
                text = text.strip();
        }    
        System.out.println("Adéu");

    }
}
