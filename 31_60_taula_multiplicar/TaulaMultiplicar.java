/*
 * Aquest programa es una taula de multiplicar
 * El resultat sera una taula de multiplicar
 */
public class TaulaMultiplicar {
    public static void main(String[] args) {
        int inici = Integer.parseInt(args [0]);
        int segon = Integer.parseInt(args [1]);
        int tercer = Integer.parseInt(args [2]);
        int quart = Integer.parseInt(args [3]);
        int multiplicar = 0;
        int multiplicar2 = 0;
        if (inici < segon) {
                for (int numero = inici;
                     numero <= segon;
                     numero++) {
                     if (tercer < quart) {
                        for (int numero1 = tercer;
                        numero1 <= quart;
                        numero1++) {
                        multiplicar = numero * numero1;
                        System.out.println(numero + " x " + numero1 + " = " + multiplicar);
                        }     
                        } else if (tercer >= quart) {
                                for (int numero1 = quart;
                                        numero1 <= tercer;
                                        numero1++) {
                                        multiplicar2 = numero * numero1;
                                        System.out.println(numero + " x " + numero1 + " = " + multiplicar2);
                                }
                        }       
                }        
        } else if (inici == segon) {
                        for (int numero = inici;
                                numero <= segon;
                                numero++) {
                                multiplicar = numero * tercer;
                                System.out.println(numero + " x " + tercer + " = " + multiplicar); 
                        }
        }
}
}
