/*
 * Programa que em repeteix les paraules que diu el client
 * el resultat seria la repeticio del que m'havia dit
 */
public class Lloro {
    public static void main(String[] args) {
        System.out.println("El lloro espera paraula:");
        String lloro = Entrada.readLine();
       while (lloro.isBlank()) {
            System.out.println("El lloro repeteix: " + lloro);
            System.out.println("El lloro espera paraula:");
            lloro = Entrada.readLine();   
        } 
            System.out.println("Adéu");
    }
}
