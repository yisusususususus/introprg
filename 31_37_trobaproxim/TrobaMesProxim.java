/*
 * Programa que em diu quin son els numeros mes proxim
 * el resultat sera el numero mes proxim
 */
public class TrobaMesProxim {
    public static void main(String[] args) {
        int ancora = 0;
        int valor = 0;
        System.out.println("Introdueix l'àncora");
        ancora = Integer.parseInt(Entrada.readLine());
        int proxim = Integer.MAX_VALUE;
        System.out.println("Introdueix un valor");
        valor = Integer.parseInt(Entrada.readLine());
        
        while (valor >= 0) {  
                if (ancora < 0) {
                        System.out.println("Àncora no vàlida");   
        }  else {                  
         if (Math.abs(valor - ancora) < Math.abs(proxim - ancora)) {
                }
         }
         System.out.println("Introdueix un valor");
         valor = Integer.parseInt(Entrada.readLine());
         } 
         
         if (proxim == Integer.MAX_VALUE){
         System.out.println("No s'ha introduït cap valor positiu");
         }
         else {
        System.out.println("El valor introduït més pròxim a " + ancora + " és " + proxim);
        }  
       }
}
