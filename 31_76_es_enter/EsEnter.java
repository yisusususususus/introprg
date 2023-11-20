/*
 * Programa que et diu si el nombre es enter
 * el resultat sera si el nombre es enter
 */
public class EsEnter {
    public static void main(String[] args) {
        System.out.println("Introdueix texts (enter sol per finalitzar)");
        String nombre = Entrada.readLine();
        boolean enter = true;
        if (!nombre.isBlank()) {
                String nombre1 = nombre.strip();
                while (enter) {
                        for (int i = 0; i < nombre.length(); i++) {
                                if (Character.isDigit(nombre.charAt(i)) || (i == 0 && nombre.charAt(i) == '+' || nombre.charAt(i) == '-')) {
                                System.out.println("És enter");
                                }
                                else {
                                enter = false; 
                                System.out.println("No és enter");
                                break;
                                }
                        }
                        break;
                }
        } else {
                System.out.println("Adéu");
        }
}
}
