/*
 * Aquest programa es una taula de multiplicar
 * El resultat sera una taula de multiplicar
 */
public class TaulaMultiplicar {
    public static void main(String[] args) {
        int inici = Integer.parseInt(Entrada.readLine());
        int segon = Integer.parseInt(Entrada.readLine());
        int tercer = Integer.parseInt(Entrada.readLine());
        int quart = Integer.parseInt(Entrada.readLine());
        int multiplicar = 0;
        int multiplicar2 = 0;
        if (inici <= segon) {
                for (int numero = inici;
                     numero <= segon;
                     numero++) {
                     multiplicar = numero * tercer;
                     System.out.println(numero + " x " + tercer + " = " + multiplicar);
                     multiplicar2 = numero * quart;
                     System.out.println(numero + " x " + quart + " = " + multiplicar2);
                }
        }
    }
}
