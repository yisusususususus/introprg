/*
*Modifica la classe Punt per utilitzar una matriu d'enters de dues dimensions, on coord[0] representa *la coordenada x i coord[1] la coordenada y. Garanteix que els tests TestPunt i TestSegment passin *sense cap modificació.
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
