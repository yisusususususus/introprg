/*
 * programa que simula un lloro que recorda les frases que li han dit
 */
// XXX aquí tots els imports. N'hi ha 5!
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileWriter;
import java.io.BufferedWriter;
public class Recordat {
    public static void main(String[] args) throws IOException {
        String cami = "records.txt";
        processaEntrada(cami);
        System.out.println("D'acord");
        mostraRecords(cami);
        System.out.println("Adéu");
    }

    /**
     * Demana frases per entrada estàndard i les guarda a un fitxer
     * @param nomFitxer: nom del fitxer
     */
    public static void processaEntrada(final String nomFitxer) throws IOException {
        
        System.out.println("El lloro pregunta paraula:");
        String text = Entrada.readLine();
        
        BufferedWriter input = new BufferedWriter(new FileWriter(nomFitxer));
        while (!text.isBlank()) {
        text = text.strip();
        System.out.println("El lloro registra: " + text);
        
        input.write(text);
        input.newLine();
        
        System.out.println("El lloro pregunta paraula:");
        text = Entrada.readLine();
       
        
        }
        input.close();
        
    }

    /**
     * Mostra el contingut del fitxer amb nom nomFitxer
     * @param nomFitxer: el nom del fitxer del que es mostrarà el contingut
     */
    public static void mostraRecords(final String nomFitxer) throws IOException {
        BufferedReader input = new BufferedReader(new FileReader(nomFitxer));
        String primera_palabra = input.readLine();
        if (primera_palabra.isEmpty()) {
                System.out.println("El lloro no recorda res");
        } else {
        System.out.println("El lloro recorda: " + primera_palabra);
         while (true) {
            String linia = input.readLine();                        
            if (null == linia) break;
            System.out.println("El lloro recorda: " + linia);
        }
        input.close();
        }
    }

}
