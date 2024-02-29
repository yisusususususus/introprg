/*
* Programa que et diu el pis on estas, el moviment i l'estat del ascensor
* El resultat seria el pis i moviment de inici i final i despres l'estat del ascensor
*/
public class Ascensor {
        private int pis = -1;
        private boolean abaix = true;
        private boolean adalt = true;
        private boolean aturat = true;
        private boolean moviment1 = true;
        private boolean pujant = true;
        private boolean baixant = true;
        public boolean esAbaix () {
                if (pis == -1) {
                        return abaix = true;
                } else {
                        return abaix = false;
                }
        }
        public boolean esAdalt () {
                return adalt;
        }
        public boolean esAturat () {
                return aturat;
        }
        public boolean esEnMoviment () {
                return moviment1;
        }
        public boolean esPujant () {
                return pujant;
        }
        public boolean esBaixant () {
                return baixant;
        }
                
        public int getPis() {
                return pis;
        }
        public void setPis(int novesPis) {
                if (novesPis >= 1 && novesPis <= 9) {
                        pis = novesPis;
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
