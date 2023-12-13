/*
 * Programa que et posa les inicials en majuscules
 * el resultat sera les inicials en majuscules
 */
public class MajusculitzaInicials {
    public static void main(String[] args) {
        System.out.println("Text?");
        String texto = Entrada.readLine();
                if (!texto.isBlank()) {
                        majusculitzaInicials (texto);    
                } else {
                        System.out.println("");
                }
        }
        public static void majusculitzaInicials(String texto) {
                        for (int pos=0; pos < texto.length(); pos++)  {
                                char letra = texto.charAt(pos);
                                if (pos==0) {
                                        System.out.print(Character.toUpperCase(letra));
                                }
                                else {
                                if (texto.charAt(pos-1)== ' ' || texto.charAt(pos-1)== '-' || texto.charAt(pos-1)== '+' || texto.charAt(pos-1)== '!' || texto.charAt(pos-1)== '%' || texto.charAt(pos-1)== '^' || texto.charAt(pos-1)== '$'){
                                        System.out.print(Character.toUpperCase(letra));
                                }
                                else if (letra == ' ') {
                                        System.out.print(Character.toLowerCase(letra));
                                } 
                                else{
                                        System.out.print(Character.toLowerCase(letra));
                                }
                                }                
                        }
        }
}

