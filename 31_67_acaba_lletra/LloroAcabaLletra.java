/*
 * Programa que em repeteix les paraules que diu el client pero si es una lletra que no sigui vocal
 * el resultat seria la repeticio del que m'havia dit pero sense vocal o signe
 */
public class LloroAcabaLletra {
    public static void main(String[] args) {
        System.out.println("El lloro pregunta paraula que finalitzi per lletra no vocal");
        String lloro = Entrada.readLine();
       while (!lloro.isBlank()) {
            char vocal = lloro.charAt(lloro.length() - 1);
            if (vocal != ('a') && vocal != ('e') && vocal != ('i') && vocal != ('o') && vocal != ('u') && vocal != ('A') && vocal != ('E') && vocal != ('I') && vocal != ('O') && vocal != ('U') &&  vocal != ('!') && vocal != ('.') && vocal != ('?')) {
            System.out.println("El lloro diu: " + lloro);
            System.out.println("El lloro pregunta paraula que finalitzi per lletra no vocal");
            lloro = Entrada.readLine();
            } else {
                System.out.println("El lloro pregunta paraula que finalitzi per lletra no vocal");
                lloro = Entrada.readLine();
            }   
        } 
         System.out.println("Adéu");
    }
}
