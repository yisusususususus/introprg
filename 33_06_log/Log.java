/*
* Aquest Log printea tota la informacio en el document log.txt
* i despres fa un return amb la informacio al USALOG
*/
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileWriter;
import java.io.BufferedWriter;
public class Log {
        private static int contador;
        public static String printError(String text) throws IOException {
                contador += 1;
                String cami = "./log.txt";
                BufferedWriter sortida = new BufferedWriter(new FileWriter(cami,true));
                sortida.write("[" + contador + "] "+"ERROR: " + text);
                sortida.newLine();
                sortida.close();
                return ("[" + contador + "] "+"ERROR: " + text);
        }
        
        public static String printWarning(String text) throws IOException {
                contador += 1;
                String cami = "./log.txt";
                BufferedWriter sortida = new BufferedWriter(new FileWriter(cami,true));
                sortida.write("[" + contador + "] "+"WARNING: " + text);
                sortida.newLine();
                sortida.close();
                return ("[" + contador + "] "+"WARNING: " + text);
        }
        
        public static String printInfo(String text) throws IOException {
                contador += 1;
                String cami = "./log.txt";
                BufferedWriter sortida = new BufferedWriter(new FileWriter(cami,true));
                sortida.write("[" + contador + "] "+"INFO: " + text);
                sortida.newLine();
                sortida.close();
                return ("[" + contador + "] "+"INFO: " + text);
        }
        
        public static String printDebug(String text) throws IOException {
                contador += 1;
                String cami = "./log.txt";
                BufferedWriter sortida = new BufferedWriter(new FileWriter(cami,true));
                sortida.write("[" + contador + "] "+"DEBUG: " + text);
                sortida.newLine();
                sortida.close();
                return ("[" + contador + "] "+"DEBUG: " + text);
        
        }
        public static void reset(){
                contador = 0;
        }
}
