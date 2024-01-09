/*
 * Programa que em diu si es valida o no la matricula
 * el resultat sera la matricula
 */
public class MatriculaValida {
    public static void main(String[] args) {
        System.out.println("Introduïu una matrícula");
        String matricula = Entrada.readLine();
                if (matricula.length() ==7 && !matricula.isBlank()){
                char primer = matricula.charAt(0);
                char segon = matricula.charAt(1);
                char tercer = matricula.charAt(2);
                char quart = matricula.charAt(3);
                char quint = matricula.charAt(4);
                char sext = matricula.charAt(5);
                char septim = matricula.charAt(6);
                esLletraValidaPerMatriculaItaliana (primer);
                esLletraValidaPerMatriculaItaliana (segon);
                esLletraValidaPerMatriculaItaliana1 (tercer);
                esLletraValidaPerMatriculaItaliana1 (quart);
                esLletraValidaPerMatriculaItaliana1 (quint);
                esLletraValidaPerMatriculaItaliana (sext);
                esLletraValidaPerMatriculaItaliana (septim);
                }
}
                public static boolean esLletraValidaPerMatriculaItaliana(char validador) {
                if (Character.toUpperCase(validador) == validador) { 
                if (Character.isLetter(validador) == true) {
                if (validador != ('I') && validador != ('O') && validador != ('Q') && validador != ('U') && validador != ('À') && validador != ('Ñ') && validador != ('ß')) {
                } else {
                System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                System.out.println("No és una matrícula italiana vàlida");
                }
                System.out.println("És una matrícula italiana vàlida");
                return true;
                }
                public static boolean esLletraValidaPerMatriculaItaliana1(char validador1) {
                
                
                if (Character.isLetter(validador1) == false) {
                if (validador1 == ('0') || validador1 == ('1') || validador1 == ('2')  || validador1 == ('3') || validador1 == ('4') || validador1 == ('5') || validador1 == ('6')  || validador1 == ('7') || validador1 == ('8') || validador1 == ('9')) {
                } else {
                System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                System.out.println("No és una matrícula italiana vàlida");
                }
                
                System.out.println("És una matrícula italiana vàlida");
                return true;
                }
                
}
 /*               if (Character.toUpperCase(segon) == segon) {
                if (Character.isLetter(segon) == true) {
                if (segon != ('I') && segon != ('O') && segon != ('Q') && segon != ('U') && segon != ('À') && segon != ('Ñ') && segon != ('ß')) {
                //System.out.println("És una matrícula italiana vàlida");
                if (Character.isLetter(tercer) == false) {
                if (tercer == ('0') || tercer == ('1') || tercer == ('2')  || tercer == ('3') || tercer == ('4') || tercer == ('5') || tercer == ('6')  || tercer == ('7') || tercer == ('8') || tercer == ('9')) {
                //System.out.println("És una matrícula italiana vàlida");
                if (Character.isLetter(quart) == false) {
                if (quart == ('0') || quart == ('1') || quart == ('2')  || quart == ('3') || quart == ('4') || quart == ('5') || quart == ('6')  || quart == ('7') || quart == ('8') || quart == ('9')) {
                //System.out.println("És una matrícula italiana vàlida");
                if (Character.isLetter(quint) == false) {
                if (quint == ('0') || quint == ('1') || quint == ('2')  || quint == ('3') || quint == ('4') || quint == ('5') || quint == ('6')  || quint == ('7') || quint == ('8') || quint == ('9')) {
                //System.out.println("És una matrícula italiana vàlida");
                if (Character.toUpperCase(sext) == sext) {
                if (Character.isLetter(sext) == true) {
                if (sext != ('I') && sext != ('O') && sext != ('Q') && sext != ('U') && sext != ('À') && sext != ('Ñ') && sext != ('ß')) {
                //System.out.println("És una matrícula italiana vàlida");
                if (Character.toUpperCase(septim) == septim) {
                if (Character.isLetter(septim) == true) {
                if (septim != ('I') && septim != ('O') && septim != ('Q') && septim != ('U') && septim != ('À') && septim != ('Ñ') && septim != ('ß')) {
                        System.out.println("És una matrícula italiana vàlida");
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                } 
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
                } else {
                        System.out.println("No és una matrícula italiana vàlida");
                }
    }
}
*/
