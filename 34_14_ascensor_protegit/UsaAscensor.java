/*
* Programa que te dice on esta l'ascensor des de fora de l'ascensor
* el resultat seria que et diu on esta l'ascensor des de fora 
*/

public class UsaAscensor {
        /* XXX */
        public static void main(String[] args) {
        
        Ascensor ascensor = new Ascensor();
        System.out.println("Pis inicial: " + ascensor.getPis());
        System.out.println("Moviment inicial: " + ascensor.getMoviment());
         
        if (args.length >= 2){
	        String nombre1 = args[0];
		boolean esEnter = true;
		int nombre = -1;
		for (int i = 0; i < nombre1.length(); i++){
		        if (Character.isDigit(nombre1.charAt(i))){
				esEnter = true;
			} else {
				esEnter = false;
				break;
			}
		}
		if (esEnter){
	         	nombre = Integer.parseInt(nombre1);
		} else {
		 	nombre = -1;
		}
		 
        String text = args[1];
	ascensor.setPis(nombre);
	ascensor.setMoviment(text);
		 
        System.out.println("Pis final: " + ascensor.getPis());
        System.out.println("Moviment final: " + ascensor.getMoviment());
                
        } else if (args.length==1){
                String nombre1 = args[0];
                boolean esEnter = true;
                int nombre = -1;
                for (int i = 0; i < nombre1.length(); i++){
                        if (Character.isDigit(nombre1.charAt(i))){
                        esEnter = true;
                        } else {
                        esEnter = false;
                        break;
                        }
                }
                if (esEnter) {
                nombre = Integer.parseInt(nombre1);
                } else {
                nombre = -1;
                }
                
                ascensor.setPis(nombre);
                System.out.println("Pis final: " + ascensor.getPis());
                System.out.println("Moviment final: " + ascensor.getMoviment());
                
        } else {
                System.out.println("Pis final: " + ascensor.getPis());
                System.out.println("Moviment final: " + ascensor.getMoviment());
        }
        }
}
