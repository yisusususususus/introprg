/*
 * Programa que et diu si el fitxer o directori existeix
 * despres et diu si es fitxer o directori
 * despres et diu els permisos del directori o fitxer
 * et diu si esta buit o no el fitxer o directori, si té alguna cosa dins et diu les coses que té el directori o els bytes del fitxer més el seu contingut i et separa el la seves extencions en .java o .txt
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.File;
import java.util.Arrays;
public class Inspecciona {
        public static void main(String[] args) throws IOException {
                for (int i = 0; i < args.length; i++) {
                        String camins = args[i];
                        File fitxer = new File(camins);
                        String argument = "Processant argument: " + camins; 
                        System.out.println(argument);
                        for (int j = 0; j < argument.length(); j++) {
                              System.out.print("="); 
                              
                        }
                        System.out.println();
                        
                        if (fitxer.exists()) {
                                if (fitxer.canRead()) {
                                        System.out.print("r");
                                } else if (!fitxer.canRead()) {
                                        System.out.print("-");
                                }
                                if (fitxer.canWrite()) {
                                        System.out.print("w");
                                } else if (!fitxer.canWrite()) {
                                        System.out.print("-");
                                }
                                if (fitxer.canExecute()) {
                                        System.out.print("x ");
                                } else if (!fitxer.canExecute()) {
                                        System.out.print("- ");
                                }
                                if (fitxer.isDirectory()) {
                                        String[] ficheros = fitxer.list();
                                        Arrays.sort(ficheros);
                                        if (ficheros.length > 0) {
                                                System.out.print("directori que conté: ");
                                                for (int f = 0; ficheros.length > f; f++) {
                                                        if (f == 0) {
                                                                System.out.print(ficheros[f]);
                                                        } else {
                                                                System.out.print(", " + ficheros[f]);
                                                        }
                                                        
                                                }
                                                System.out.println();
                                        } else {
                                                System.out.println("directori buit");
                                        } 
                                } 
                                if (fitxer.isFile()) {
                                        if (fitxer.length() > 0) {
                                                System.out.println("fitxer de mida en bytes: " + fitxer.length());
                                                
                                                if (args[i].contains("java") || args[i].contains("txt")) { 
                                                System.out.println("Amb els continguts:");
                                                FileReader fileReader = new FileReader(fitxer);
                                                BufferedReader input = new BufferedReader(fileReader);
                                                while (true) {
                                                        String linia = input.readLine();
                                                        if (null == linia) break;
                                                        System.out.println("|" + linia + "|");
                                        }
                                        }
                                        } else {
                                                System.out.println("fitxer buit");
                                        }
                                }
                        } else {
                                System.out.println("No trobat");
                        }
                                            
                }
                
        }
}
