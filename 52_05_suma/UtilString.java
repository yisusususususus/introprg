/*
* Demanen afegir un nou test per verificar que el mètode "suma" de la classe Punt funcioni correctament, afegint el codi proporcionat. Després d'executar les proves, s'espera que el codi d'exemple "UsaPunt" també funcioni correctament. No es demana modificar els tests previs, simplement afegir nous tests a TestPunt.java.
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
