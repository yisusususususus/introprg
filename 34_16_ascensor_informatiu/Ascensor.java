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
                if (pis == 10) {
                        return adalt = true;
                } else {
                        return adalt = false;
                }
        }
        public boolean esAturat () {
                if (moviment.equals("aturat")) {
                        return aturat = true;
                } else {
                        return aturat = false;
                }
        }
        public boolean esEnMoviment () {
                if (moviment.equals("en moviment")) {
                        return moviment1 = true;
                } else {
                        return moviment1 = false;
                }
        }
        public boolean esPujant () {
                if (moviment.equals("pujant")) {
                        return pujant = true;
                } else {
                        return pujant = false;
                }
        }
        public boolean esBaixant () {
                if (moviment.equals("baixant")) {
                        return baixant = true;
                } else {
                        return baixant = false;
                }
        }
                
        public int getPis() {
                return pis;
        }
        public void setPis(int novesPis) {
                if (novesPis >= 1 && novesPis <= 10) {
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
