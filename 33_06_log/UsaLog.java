import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class UsaLog {
   public static void main(String[] args) throws IOException {
       String logFileName = "log.txt";
       
       // Crear un BufferedWriter para escribir manualmente en el archivo de registro
       BufferedWriter salida = new BufferedWriter(new FileWriter(logFileName, true));

       // Llamadas a los métodos de Log
       Log.printError("Això és un error greu");
       Log.printWarning("Això és un avís");
       
       for (int i = 0; i < args.length; i++) {
           Log.printInfo(String.format("Argument %d: %s", i, args[i]));
       }

       Log.reset(); // Reiniciar el contador

       Log.printDebug("Aquí s'acaba el main()");

       // Cerrar el BufferedWriter después de utilizarlo
       salida.close();
   }
}

