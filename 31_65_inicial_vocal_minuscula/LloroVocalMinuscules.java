/*
 * Programa que em repeteix les paraules que diu el client en minuscules, si es en majuscules preguntara una altra vegada
 * el resultat seria la repeticio del que m'havia dit en minuscules
 */
public class LloroVocalMinuscules {
    public static void main(String[] args) {
        System.out.println("El lloro pregunta paraula que comenci amb vocal en minúscules");
        String lloro = Entrada.readLine();
       while (!lloro.isBlank()) {
            if (lloro.toLowerCase() == lloro) {
            char a = lloro.charAt(0);
            char e = lloro.charAt(0);
            if (Character.isLetter(a) && Character.isLetter(e)) {
            System.out.println("El lloro diu: " + lloro);
            System.out.println("El lloro pregunta paraula que comenci amb vocal en minúscules");
            lloro = Entrada.readLine();
            } else {
                System.out.println("El lloro pregunta paraula que comenci amb vocal en minúscules");
                lloro = Entrada.readLine();
            }   
        }
        } 
         System.out.println("Adéu");
    }
}
