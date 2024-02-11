/*
 * Programa que que envia un fitxer origen que despres amb el fitxer traduccio es comparan entre ells
 * I se substitueix les linies que siguin igual entre elles i es guarda en el fitxer destinacio
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileWriter;
import java.io.BufferedWriter;
public class Traduccio {
    public static void main(String[] args) throws IOException { 
        if (args.length == 3) {
        String origen = args[0];
        String traduccio = args[1];
        String destinacio = args[2];
        tradueix(origen, traduccio, destinacio);
        } else {
              System.out.println("ERROR: Cal especificar els fitxers origen, traduccio i destinació");  
        }
        
    }

    public static void tradueix(String fitxerOrigen, String fitxerTraduccio, String fitxerDestinacio) throws IOException {
        FileReader fileReader = new FileReader(fitxerOrigen);
        BufferedReader input = new BufferedReader(fileReader);
        BufferedWriter sortida = new BufferedWriter(new FileWriter(fitxerDestinacio));
                while (true) {
                        String linia = input.readLine();
                        if (null == linia) break;
                        String nuevalinia = tradueixLinia(linia, fitxerTraduccio);
                        sortida.write(nuevalinia);
                        sortida.newLine();
                            
                }
                sortida.close();
                
        input.close();
    }
        
        
        
    public static String tradueixLinia(String linia, String fitxerTraduccio) throws IOException {
        FileReader fileReader = new FileReader(fitxerTraduccio);
        BufferedReader input = new BufferedReader(fileReader);
                while (true) {
                        String liniatraduccio = input.readLine();
                        if (null == liniatraduccio) break;
                        String[] arraylinia  = liniatraduccio.split(",");
                        linia = linia.replace(arraylinia[0],arraylinia[1].trim());
                        
                }
                input.close();
                return linia;
        
    }
        

}
