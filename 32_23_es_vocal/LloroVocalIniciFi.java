/*
 * Programa que em repeteix les paraules que diu el client en minuscules, si es en majuscules preguntara una altra vegada
 * el resultat seria la repeticio del que m'havia dit en minuscules
 * Programa que em repeteix les paraules que diu el client en minuscules, si es en majuscules preguntara una altra vegada
 * el resultat seria la repeticio del que m'havia dit en minuscules
 */
public class LloroVocalIniciFi {
    public static void main(String[] args) {
        System.out.println("El lloro demana paraula amb vocal a l'inici o/i final");
        String lloro = Entrada.readLine();
        
        while (!lloro.isBlank()) {
                char vocal = lloro.toLowerCase().charAt(0);
                if (vocal == ('a') || vocal == ('e') || vocal == ('i') || vocal == ('o') || vocal == ('u') || vocal == ('à') || vocal == ('á') || vocal == ('è') || vocal == ('é') || vocal == ('í') || vocal == ('ì') || vocal == ('ò') || vocal == ('ó') || vocal == ('ù') || vocal == ('ú')) {
                        System.out.println("El lloro diu: " + lloro);
                } else {
                        LloroVocalMinuscules (lloro);
                }
                System.out.println("El lloro demana paraula amb vocal a l'inici o/i final");
                lloro = Entrada.readLine();
        }
        adeu ();
        
}

        public static void adeu () {
                System.out.println("El lloro demana confirmació per finalitzar");
                String confirmacio = Entrada.readLine();
                boolean confirma = UtilitatsConfirmacio.respostaABoolean(confirmacio);
                if (confirma) {
                        System.out.println("Adéu");
                        
                } else {
                        
                }
        }

        public static void LloroVocalMinuscules(String lloro) {
               while (!lloro.isBlank()) {
                    char vocal = lloro.charAt(lloro.length() - 1);
                        if (vocal == ('a') || vocal == ('e') || vocal == ('i') || vocal == ('o') || vocal == ('u') || vocal == ('à') || vocal == ('á') || vocal == ('è') || vocal == ('é') || vocal == ('í') || vocal == ('ì') || vocal == ('ò') || vocal == ('ó') || vocal == ('ù') || vocal == ('ú')) { 
                        System.out.println("El lloro diu: " + lloro);
                        break;
                        } else {
                        System.out.println("El lloro demana paraula amb vocal a l'inici o/i final");
                        lloro = Entrada.readLine();
                        }   
                        } 
                adeu ();            

        } 
                              
}     
