/*
 * Programa que et diu un text depenent de les vegades que volguis
 * el resultat sera el text depenent del nombre que li posis
 */
public class NotaMesAlta {
    public static void main(String[] args) {
    
        System.out.println("Introdueix les notes (-1 per finalitzar)");
        int nota = Integer.parseInt(Entrada.readLine());
        int alta = -1;
        int notes = 0;
        
                while (nota != -1) {
                        if (nota > 0 && nota < 10) {
                                if (notes == 0) {
                                        alta = nota;
                                } else if (nota > alta) {
                                        alta = nota;
                                }
                        notes++;
                        nota = Integer.parseInt(Entrada.readLine());
                        } else {
                                nota = Integer.parseInt(Entrada.readLine());
                        }
                }
                
                if (notes >= 2) {
                        System.out.println("La nota més alta és " + alta);
                } else {
                        System.out.println("Com a mínim calen dues notes");
                }
        }
}
               
