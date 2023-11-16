/*
 * Programa que endevina el nombre
 * el resultat sera la endeviació del nombre que ha posat el client
 */
public class Endevina {
    public static void main(String[] args) {
        String valorNO;
        int resultat = 42; 
        System.out.println("Nombre?");
        valorNO = Entrada.readLine();
        boolean nombre = true;
        int valorSI;
                if (!valorNO.isEmpty()){
                        while (nombre) {
                                if (Character.isDigit(valorNO.charAt(0)) == true || valorNO.charAt(0) == '-') {
                                valorSI = Integer.parseInt(valorNO);
                                        if (valorSI < resultat && valorSI > 0) {
                                        System.out.println("Massa petit");
                                        } else if (valorSI > resultat && valorSI <=100) {
                                        System.out.println("Massa gran");
                                        } else if (valorSI <= 0 || valorSI > 100) {
                                        System.out.println("Fora de rang");
                                        
                                        } else if (valorSI == resultat) {
                                        System.out.println("Has encertat!");
                                        break;
                                        } 
                                } else {
                                System.out.println("Només nombres");
                                nombre = true;
                                }
                        
                                System.out.println("Nombre?");
                                valorNO = Entrada.readLine();
                                if (!valorNO.isEmpty()){
                                nombre = true;
                                } else {
                                nombre = false;
                                System.out.println("Cancel·lat!");
                                }
                        }
                } else {
                System.out.println("Cancel·lat!");
                }                   
        } 
}
