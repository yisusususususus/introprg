/*
 * programa que mostra el seu propi codi
 * Nota: pressuposa que el codi font es troba en la mateixa carpeta que
 * l'executable.
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class FitxerVocalIniciFi {
    public static void main(String[] args) throws IOException {
        String cami = "frases.txt";
        BufferedReader input = new BufferedReader(new FileReader(cami));
        while ((cami=input.readLine())!=null) {
                char primera = cami.charAt(0);
                char ultima = cami.charAt(cami.length() -1);
                boolean vocal = UtilString.esvocal(primera, ultima);
                if (vocal){


                        System.out.println(cami);
                }
         }
        input.close();
    }
    
}
