/*
* Programa que te dice on esta l'ascensor des de fora de l'ascensor
* el resultat seria que et diu on esta l'ascensor des de fora 
*/

public class Ascensor {
        private int pis = -1;
        public int getPis() {
                return pis;
        }
        public void setPis(int novesPis) {
                if (novesPis >= -1 || novesPis <= 10) {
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
