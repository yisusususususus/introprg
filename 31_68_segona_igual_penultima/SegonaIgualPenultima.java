/*
 * Programa que em repeteix les paraules que ens demana el penultim caracter
 * el resultat seria la repeticio del del penultim caracter
 */
public class SegonaIgualPenultima {
    public static void main(String[] args) {
       System.out.println("Ves introduïnt texts (finalitza amb enter sol)");
       String texto = Entrada.readLine();
       while (!texto.isBlank()) {
            if (texto.length() > 1) {
                char segona = texto.charAt(1);
                char penultim = texto.charAt(texto.length() - 2);
                if (segona == penultim) {
                        System.out.println("Segona igual a penúltima");
                } else{
                        System.out.println("Segona diferent de penúltima");
                }  
               
              } else {
                        System.out.println("Segona diferent de penúltima");
        }
        texto = Entrada.readLine();
        }
         
         System.out.println("Adéu");
    }
}
