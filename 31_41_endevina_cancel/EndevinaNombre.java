/*
 * Programa que endevina el nombre
 * el resultat sera la endeviació del nombre que ha posat el client
 */
public class EndevinaNombre {
    public static void main(String[] args) {
        System.out.println("Ves introduint enters entre 1 i 100 fins que encertis el que jo he pensat");
        String valorNO;
        int resultat = 42; 
        System.out.println("Introdueix un valor");
        valorNO = Entrada.readLine();
        int valor;
        if (valorNO.isEmpty()){
        System.out.println("Cancel·lat!");
        }
        if (!valorNO.isEmpty()){
                valor = Integer.parseInt(valorNO);
                
                while (!valorNO.isEmpty())  {
                        valor = Integer.parseInt(valorNO);
                        if (valor != resultat) {
                                if (valor < resultat && (valor>=1 && valor <=100) ){
                                        System.out.println("És més gran que " + valor);
                                        System.out.println("Introdueix un valor");
                                        valorNO = Entrada.readLine();
                                } else if (valor > resultat && (valor>=1 && valor <=100)) {
                                        System.out.println("És més petit que " + valor);
                                        System.out.println("Introdueix un valor");
                                        valorNO = Entrada.readLine();
                                } else if (valor <= 0) {
                                        System.out.println("Com a mínim 1");
                                        System.out.println("Introdueix un valor");
                                        valorNO = Entrada.readLine();
                                } else if (valor > 100) {
                                        System.out.println("Com a màxim 100");
                                        System.out.println("Introdueix un valor");
                                        valorNO = Entrada.readLine();
                                }
                        }else {
                                valorNO="";
                        }        
        }
        
        if (valor==resultat){
                System.out.println("Has encertat!");
        } else if (valorNO.isEmpty() && valor != resultat) {
                System.out.println("Cancel·lat!");
        } 
        }
}
}
