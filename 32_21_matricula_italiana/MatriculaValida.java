/*
 * Programa que em diu si es valida o no la matricula
 * el resultat sera la matricula
 */
public class MatriculaValida {
    public static void main(String[] args) {
    
        System.out.println("Introduïu una matrícula");
        String matricula = Entrada.readLine();
        
                if (matricula.length() == 7 && !matricula.isBlank()){
                        char primer = matricula.charAt(0);
                        char segon = matricula.charAt(1);
                        char tercer = matricula.charAt(2);
                        char quart = matricula.charAt(3);
                        char quint = matricula.charAt(4);
                        char sext = matricula.charAt(5);
                        char septim = matricula.charAt(6);
                        if (esLletraValidaPerMatriculaItaliana (primer) && esLletraValidaPerMatriculaItaliana (segon) && esLletraValidaPerMatriculaItaliana1 (tercer) && esLletraValidaPerMatriculaItaliana1 (quart) && esLletraValidaPerMatriculaItaliana1 (quint) && esLletraValidaPerMatriculaItaliana (sext) && esLletraValidaPerMatriculaItaliana (septim)) {
                        System.out.println("És una matrícula italiana vàlida");
                        }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
        }
        public static boolean esLletraValidaPerMatriculaItaliana(char validador) {
                if (Character.isLetter(validador) && Character.toUpperCase(validador) == validador) { 
                        if (validador != 'I' && validador != 'O' && validador != 'Q' && validador != 'U' && validador != 'À' && validador != 'Ñ' && validador != 'ß' && validador != 'あ' && validador != 'で' && validador != 'È' && validador != 'É') {
                                return true;
                        } else {
                                System.out.println("No és una matrícula italiana vàlida");
                                return false;
                        }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                        return false;
                }
        }
        public static boolean esLletraValidaPerMatriculaItaliana1(char validador1) {        
                
                if (!Character.isLetter(validador1)) {
                        if (validador1 >= '0' && validador1 <= '9') {
                                return true;
                        } else {
                                System.out.println("No és una matrícula italiana vàlida");
                                return false;
                        }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                        return false;
                }
        }
}

