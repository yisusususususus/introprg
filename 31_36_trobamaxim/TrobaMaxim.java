/*
 * Programa que em diu quin es el valor maxim d'un valor que hem demanat
 * el resultat sera el valor maxim 
 */
public class TrobaMaxim {
    public static void main(String[] args) {
        System.out.println("Introdueix un valor");
        int maxim = 0;
        int valor = Integer.parseInt(Entrada.readLine());
        while (valor >= 0) {
            System.out.println("Introdueix un valor");
            valor = Integer.parseInt(Entrada.readLine());
            if (valor >= maxim) {
                maxim=valor;
                
            }
}
             System.out.println("El màxim és " + maxim);
}
}
