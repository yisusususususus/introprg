/*
* Programa que et diu com esta el GatRenat depenent de com esta et dona una resposta o un altre
* El resultat et diu com esta el GatRenat depenent de la seva postura 
*/
public class GatRenat {
        private int vides = 7;
        private String posicio = "estirat";
        private String Aixecat = "ja m'aixeco";
        private String Seu = "ja m'assec";
        private String Estirat = "ja m'estiro";
        private boolean esEstirat = true;
        private boolean esDret = false;
        private boolean esAssegut = false;
        private boolean dret = false;
        private boolean estirat = true;
        private boolean assegut = false;
        private boolean viu = true;
        
        public int getVides(){
                return vides;
        }
        public void setVides(int novesVides) {   // modifica el nombre de vides si ens donen un de vàlid
                if (novesVides >= 0) {
                    vides = novesVides;    
                }
        }
        public String getPosicio() {
                return posicio;
        }
        public void setPosicio(String novesPosicio) {   
                if (novesPosicio.equals("dret") || novesPosicio.equals("assegut") || novesPosicio.equals("estirat")) {
                    posicio = novesPosicio;
                }
        }
        public String seu() {
                String res = "passo de fer res";
                if(!esAssegut){
                        esEstirat = false;
                        esDret=false;
                        esAssegut=true;
                        estirat = false;
                        dret=false;
                        assegut=true;
                        return Seu;
                }
                return res;
        }

        public String estirat() {
                String res = "passo de fer res";
                if(!esEstirat){
                        esEstirat = true;
                        esDret=false;
                        esAssegut=false;
                        estirat = true;
                        dret=false;
                        assegut=false;
                        return Estirat;
                }
                return res;
        }
        
        public String aixecat() {   
                String res = "passo de fer res";
                if(!esDret){
                        esEstirat = false;
                        esDret=true;
                        esAssegut=false;
                        estirat = false;
                        dret=true;
                        assegut=false;
                        return Aixecat;
                }
                return res;

        }
        public boolean esDret(){
                if (posicio.equals("dret")){
                        dret = true;
                } else {
                        dret = false;   
                }
                return dret;
         
        }
        public boolean esAssegut(){
                if (posicio.equals("assegut")){
                        assegut = true;
                } else {
                        assegut = false;   
                }
                
                return assegut;
         
        }
        public boolean esEstirat(){
                if (posicio.equals("estirat")){
                        estirat = true;
                } else {
                        estirat = false;   
                }
                
                return estirat;
         
        }
        public boolean esViu(){ 
                if (vides>0){
                        viu = true;
                } else {
                        viu = false;   
                }
                return viu;    
        }
}
