/*
*Programa que fa un ascensor on et diu en forma d'escala on esta el ascensor i el seu pis
*El resultat seria on esta el ascensor i el seu pis
*/
public class Ascensor {
    int pis = 0;

    public static Ascensor[] creaAscensorsEnEscala(int quants) {
        Ascensor[] ascensors = new Ascensor();
        
        for (int i = 0; i < quants; i++) {
                ascensors.pis++;
        }
        return ascensors;
        
    }

    public static void main(String[] args){
        int quants = 0;
        
        Ascensor[] ascensors = creaAscensorsEnEscala(quants);
        if (quants > 0) {
        for (int i = 0; i < ascensors.length; i++) {
            System.out.printf("Ascensor %d al pis %d%n", i, ascensors[i].pis);
        }
        } else {
                System.out.println("Cap ascensor");
        }
    }
}
