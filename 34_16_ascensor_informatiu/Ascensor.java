/*
* Programa que et diu el pis on estas, el moviment i l'estat del ascensor
* El resultat seria el pis i moviment de inici i final i despres l'estat del ascensor
*/
public class Ascensor {
        private int pis = -1;
        private boolean abaix = true;
        private boolean adalt = false;
        private boolean aturat = true;
        private boolean moviment1 = false;
        private boolean pujant = false;
        private boolean baixant = false;
        public boolean esAbaix () {
                if (pis == -1) {
                        return true;
                } else {
                        return false;
                }
        }
        public boolean esAdalt () {
                if (pis == 10) {
                        return true;
                } else {
                        return false;
                }
        }
        public boolean esAturat () {
                if (moviment.equals("aturat")) {
                        return true;
                } else {
                        return false;
                }
        }
        public boolean esEnMoviment () {
                if (moviment.equals("pujant") || moviment.equals("pujant")) {
                        return true;
                } else {
                        return false;
                }
        }
        public boolean esPujant () {
                if (moviment.equals("pujant")) {
                        return true;
                } else {
                        return false;
                }
        }
        public boolean esBaixant () {
                if (moviment.equals("baixant")) {
                        return true;
                } else {
                        return false;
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
                if (novesMoviment.equals("aturat") || novesMoviment.equals("pujant") || novesMoviment.equals("baixant")) {
                        moviment = novesMoviment;
                }
        }
       
        public String comEsta() {
                String estat = moviment + " al pis " + pis;
                return estat;
        }

}
