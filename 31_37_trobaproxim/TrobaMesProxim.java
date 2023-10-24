/*
 * Programa que em diu quin son els numeros mes proxim
 * el resultat sera el numero mes proxim
 */
public class TrobaMesProxim {
    public static void main(String[] args) {
        System.out.println("Introdueix l'àncora");
        int ancora = Integer.parseInt(Entrada.readLine());

        
        if (ancora<=0){
                System.out.println("Àncora no vàlida");
                System.exit(0);  
        }
        System.out.println("Introdueix un valor");        
        int valor = Integer.parseInt(Entrada.readLine());
        int proxim = Integer.MAX_VALUE;
        while (valor >= 0){                                    
                if (Math.abs(valor - ancora) < Math.abs(proxim - ancora) || Math.abs(valor-ancora)== Math.abs(proxim-ancora) && valor<proxim) {
                        proxim=valor;                        
                } 
                System.out.println("Introdueix un valor");
                valor = Integer.parseInt(Entrada.readLine());
                } if (valor<0){
                System.out.println("No s'ha introduït cap valor positiu");
                System.exit(0);
                }
                
        
        System.out.println("El valor introduït més pròxim a " + ancora + " és " + proxim);
}
}

