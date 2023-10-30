/*
 * Programa que em diu els valors inicials i finals mitjançant salts fins arribar al final
 * el resultat sera els salts que ha donat per arribar al numero final
 */
 public class EntersIniciFi {
    public static void main(String[] args) {
        System.out.println("Valor inicial?");
        int numero = Integer.parseInt(Entrada.readLine());
        System.out.println("Valor final?");
        int numero2 = Integer.parseInt(Entrada.readLine());
        System.out.println("Salt?");
        int salt = Integer.parseInt(Entrada.readLine());
                while (numero <= numero2 && salt > 0 && (numero + salt) < numero2 ) {
                        System.out.println(numero); 
                        numero = numero + salt;
}
        System.out.println(numero);
}
}
