/* 
* Programa que extreu els nombres que conte un text
* el resultat sera el nombres que conte aquest text
*/
public class ExtreuNombres {
    public static void main(String[] args){
        System.out.println("Text?");
        String text = Entrada.readLine();
        String nombres = extreuNombres(text);
        System.out.println(nombres);
    }

    // extreu els nombres i els retorna concatenats
    public static String extreuNombres(String text) {
        if (text.isEmpty()) {      // cas base
            //return;
        }

        // tracta pas actual
        char primer = text.charAt(0);
        if (Character.isDigit(primer)) {
            System.out.print(primer);
        }

        // tracta pas recursiu
        if (text.length() > 1){
                String restaText = text.substring(1);  // resta del text
                extreuNombres(restaText);
        }      // crida recursiva
        return text;
        // composa resultat
    }
}
