/*
 * Programa que em diu quin son els numeros mes proxim
 * el resultat sera el numero mes proxim
 */
public class TrobaMesProxim {
    public static void main(String[] args) {
        System.out.println("Introdueix l'àncora");
        String ancora = Entrada.readLine();
        int proxim = Integer.MAX_VALUE;
        System.out.println("Introdueix un valor");
        int valor = Integer.parseInt(Entrada.readLine());
        int ancoraReal=0;
 
        while (valor >= 0) {  
                if (!ancora.isEmpty()) {
                ancoraReal = Integer.parseInt(ancora);
                        if (ancoraReal<0){
                                System.out.println("Àncora no vàlida");   
                        }
                }                    
                if (Math.abs(valor - ancoraReal) < Math.abs(proxim - ancoraReal)) {
                        if ((valor < proxim)){
                                proxim=valor;
                        }
                } 
         
         if (valor >= 0){
         }
         else {
                System.out.println("No s'ha introduït cap valor positiu");
        }
        System.out.println("Introdueix valor");
        valor = Integer.parseInt(Entrada.readLine());   
       }
        System.out.println("El valor introduït més pròxim a " + ancoraReal + " és " + proxim);
}
}
