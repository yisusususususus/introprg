/*
 * Programa que em diu quin es el valor maxim d'un valor que hem demanat
 * el resultat sera el valor maxim 
 */
public class TrobaMaxim {
    public static void main(String[] args) {
        int maxim = 0;
        System.out.println("Introdueix un valor");
        int valor = Integer.parseInt(Entrada.readLine());
 
        while (valor >= 0) {
            if (valor > maxim) {
                maxim=valor;
            }
            System.out.println("Introdueix un valor");
            valor = Integer.parseInt(Entrada.readLine()); 
            
        }
        System.out.println("El màxim és " + maxim);
}
}
