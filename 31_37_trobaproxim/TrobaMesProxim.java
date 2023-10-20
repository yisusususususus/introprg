/*
 * Programa que em diu quin son els numeros mes proxim
 * el resultat sera el numero mes proxim
 */
public class TrobaMesProxim {
    public static void main(String[] args) {
        System.out.println("Introdueix l'àncora");
        String ancora = Entrada.readLine();
        System.out.println("Introdueix un valor");
        String valor = Entrada.readLine();
        int proxim = Integer.MAX_VALUE;
        int valorReal=0;
        int ancoraReal=0;
        while (valorReal >= 0) {  
                if (!ancora.isEmpty()) {
                ancoraReal = Integer.parseInt(ancora);
                        if (ancoraReal<0){
                                System.out.println("Àncora no vàlida");
                                return;   
                        }
                }
                if (!valor.isEmpty()) {
                        valorReal = Integer.parseInt(valor);
                }else if (valor.isEmpty()){
                        System.out.println("Valor no correcte");
                        break;
                }                                    
                if (Math.abs(valorReal - ancoraReal) < Math.abs(proxim - ancoraReal)) {
                        if ((valorReal < proxim)){
                                proxim=valorReal;
                        }
                } 
         
         if (valorReal >= 0){
         }
         else {
                System.out.println("No s'ha introduït cap valor positiu");
                break;
        }
        System.out.println("Introdueix un valor");
        valor = Entrada.readLine();
        valorReal= Integer.parseInt(valor);
       }
        System.out.println("El valor introduït més pròxim a " + ancoraReal + " és " + proxim);
}
}
