/*
 * Programa que em diu si es valida o no la matricula
 * el resultat sera la matricula
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileWriter;
import java.io.BufferedWriter;
public class ClassificaMatricules {
    public static void main(String[] args) throws IOException {
        String llegides = "llegides.txt";
        BufferedReader llegir = new BufferedReader(new FileReader(llegides));
        String italiane = "italianes.txt";
        BufferedWriter sortida = new BufferedWriter(new FileWriter(italiane,true));
        String desconegut = "desconegudes.txt";
        BufferedWriter sortida1 = new BufferedWriter(new FileWriter(desconegut, true));
        
        while (true) {
                String matricula = llegir.readLine();
                if (null==matricula) break;
                matricula = matricula.strip();
                        boolean valides = matriculaItalianaValida(matricula);
                                if (valides) {
                                sortida.write(matricula);
                                sortida.newLine();
                                } else {
                                sortida1.write(matricula);
                                sortida1.newLine();
                                }
        }
        llegir.close();
        sortida.close();
        sortida1.close();
        } 
        
        public static boolean matriculaItalianaValida(String matricula) {
                if (matricula.length() == 7 && !matricula.isBlank()) {
                        char primer = matricula.charAt(0);
                        char segon = matricula.charAt(1);
                        char tercer = matricula.charAt(2);
                        char quart = matricula.charAt(3);
                        char quint = matricula.charAt(4);
                        char sext = matricula.charAt(5);
                        char septim = matricula.charAt(6);
                        if (esLletraValidaPerMatriculaItaliana (primer) && esLletraValidaPerMatriculaItaliana (segon) && esLletraValidaPerMatriculaItaliana1 (tercer) && esLletraValidaPerMatriculaItaliana1 (quart) && esLletraValidaPerMatriculaItaliana1 (quint) && esLletraValidaPerMatriculaItaliana (sext) && esLletraValidaPerMatriculaItaliana (septim)) {
                        
                        }
                }
                return true; 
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
