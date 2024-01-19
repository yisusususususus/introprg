/*
*El programa et diu si el argument es enter o no es enter
* el resultat del programa seria el argument que has posat es un numero enter o no
*/

public class Arguments{
        public static void main (String[] args){
        
        if (args.length == 0){
                System.out.println("Cap argument");
        } else {
        
                for (int numero = 0; numero < args.length; numero++){
                        if (UtilString.esEnter(args[numero])){
                                System.out.println("[" + numero + "] " + "\"" + args[numero] + "\"" + ": és enter");
                        } else {
                                System.out.println("[" + numero + "] " + "\"" + args[numero] + "\"" + ": no és enter");
                        }
                 }
        }    
        }
}
