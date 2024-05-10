/*
*Demanen modificar la classe Punt per usar una matriu d'enters de dues dimensions per a les coordenades *x i y. L'objectiu és que els tests TestPunt i TestSegment passin sense alterar-los.
*/
public class UtilString {
        public static boolean esEnter(String text) {
	        boolean esEnter = true;
	        int i = 1;
	        if (text.length() > 0) {
	        if(text.charAt(0) == '+' || text.charAt(0) == '-' || Character.isDigit(text.charAt(0))){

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
