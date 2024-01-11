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
            if (lloro.toLowerCase() == lloro) {
            char vocal = lloro.charAt(0);
            if (vocal == ('a') || vocal == ('e') || vocal == ('i') || vocal == ('o') || vocal == ('u')) {
            
            System.out.println("El lloro diu: " + lloro);
            System.out.println("El lloro demana paraula amb vocal a l'inici o/i final");
            lloro = Entrada.readLine();
            } else {
                LloroVocalMinuscules (lloro, vocal);
                System.out.println("El lloro demana paraula amb vocal a l'inici o/i final");
                lloro = Entrada.readLine();
            }   
        } else {
                System.out.println("El lloro demana paraula amb vocal a l'inici o/i final");
                lloro = Entrada.readLine();
        }
        }
        adeu (lloro);
        return;
}
        public static void adeu (String confirmacio) {
                System.out.println("El lloro demana confirmació per finalitzar");
                confirmacio = Entrada.readLine();
                boolean confirma = UtilitatsConfirmacio.respostaABoolean(confirmacio);
                if (confirma) {
                        System.out.println("Adéu");
                } else {
                        return;
                }
        //return;
        }

            public static void LloroVocalMinuscules(String lloro, char lletra) {
               while (!lloro.isBlank()) {
                    lletra = lloro.charAt(lloro.length() - 1);
                    if (lletra == ('a') || lletra == ('e') || lletra == ('i') || lletra == ('o') || lletra == ('u')) { 
                        System.out.println("El lloro diu: " + lloro);
                        System.out.println("El lloro demana paraula amb vocal a l'inici o/i final");
                        lloro = Entrada.readLine();
                        } else {
                        System.out.println("El lloro demana paraula amb vocal a l'inici o/i final");
                        lloro = Entrada.readLine();
                        return;
                        }   
                        } 
                        adeu (lloro);
                        return;
        } 
                              
}

      
