/*
* Programa que et diu el pis on estas, el moviment i l'estat del ascensor
* El resultat seria el pis i moviment de inici i final i despres l'estat del ascensor
*/
public class Ascensor {
        private String pis = "-1";
        private boolean abaix = true;
        private boolean adalt = true;
        private boolean aturat = true;
        private boolean moviment1 = true;
        private boolean pujant = true;
        private boolean baixant = true;
        public String getPis() {
                return pis;
        }
        public void setPis(String novesPis) {
                if (novesPis.equals("1") || novesPis.equals("2") || novesPis.equals("3") || novesPis.equals("4") || novesPis.equals("5") || novesPis.equals("6") || novesPis.equals("7") || novesPis.equals("8") || novesPis.equals("9")) {
                
                        pis = novesPis;
                } else if (novesPis.equals("planta baixa")) {
                        pis = "-1";
                }
        }
        private String moviment = "aturat";
        public String getMoviment() {
                return moviment;
        }
        public void setMoviment(String novesMoviment) {
                if (novesMoviment.equals("aturat") || novesMoviment.equals("pujant") || novesMoviment.equals("baixant") || novesMoviment.equals("abaix") || novesMoviment.equals("adalt") || novesMoviment.equals("en moviment")) {
                        moviment = novesMoviment;
                }
        }
       
        public String comEsta() {
                String estat = moviment + " al pis " + pis;
                return estat;
        }

}
