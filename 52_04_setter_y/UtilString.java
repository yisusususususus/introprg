/*
*Demanen afegir el mètode setY() a la classe Punt, seguint un procediment similar al de setX(), verificant primer que falli, després realitzant els canvis necessaris perquè passin les proves. Després d'això, s'espera que la classe "UsaPunt" funcioni correctament, definint les coordenades amb els arguments d'entrada.
*/
public class UtilString {
        public static boolean esEnter(String text) {
	        boolean esEnter = true;
	        int i = 1;
	        if (text.length() > 0) {
	        if(text.charAt(0) == '+' || text.charAt(0) == '-' || Character.isDigit(text.charAt(0))) {

		        while(esEnter && i < text.length()) { 
			        if (Character.isDigit(text.charAt(i))) {
				        esEnter = true;
			        } else {
				        esEnter = false;
			        }
			        i++;
		        }
		        if (esEnter) {
			        return true;
		        } else {
			        return false;
		        }
	        }else {
		        return false;
	        }	
        } else {
		        return false;
        }
        }
}
