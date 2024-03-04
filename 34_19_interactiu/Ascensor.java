/*
* Programa que et diu el pis on estas, el moviment i l'estat del ascensor
* El resultat seria el pis i moviment de inici i final i despres l'estat del ascensor
*/
public class Ascensor {
        private int pis = -1;
        private boolean abaix = true;
        private boolean adalt = false;
        private boolean aturat = true;
        private boolean pujant = false;
        private boolean baixant = false;
        
        public boolean arrencaAmunt() {
                if (aturat) {
                        aturat = false;
                        pujant = true;
                        baixant = false;
                return true;
                }
                return false;
        }
        public boolean arrencaAbaix() {
                if (aturat) {
                        aturat = false;
                        pujant = false;
                        baixant = true;
                        return true;
                }
        return false;
        }
        public int seguentPis() {
                if (aturat) {
                        return pis;
                }
                if (pujant) {
                        if (pis == 9) {
                                pujant = false;
                                baixant = true;
                                return pis;
                        } else {
                                return ++pis;
                        }
                } else if (baixant) {
                        if (pis == 0) {
                                baixant = false;
                                pujant = true;
                                return pis;
                        } else {
                                return --pis;
                        }
                }
        return pis; // En caso de error
        }
        public void aturat() {
                aturat = true;
                pujant = false;
                baixant = false;
        }
        public String comEsta() {
                String estat = "";
                if (aturat) {
                        estat = "aturat";
                } else if (pujant) {
                        estat = "pujant";
                } else if (baixant) {
                        estat = "baixant";
                }
                return estat + " al pis " + pis;
        }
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
                if (moviment.equals("pujant") || moviment.equals("baixant")) {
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
                if (novesPis >= 0 && novesPis <= 10) {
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
       

}
