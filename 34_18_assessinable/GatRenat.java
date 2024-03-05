/*
 * Mata el gat Renat 3 cops
 * - el primers amb totes les vides
 * - el segon amb una sola vida
 * - el tercer amb dos vides
 * Després de matar-lo "del tot" prova un altre cop… per si de cas
 * Finalment el gat Renat acaba tenint tres vides però no les
 * pot aprofitar gaire pequè el programa s'acaba.
 */
public class GatRenat {
        private int vides = 7;
        private String posicio = "estirat";
        private String Aixecat = "ja m'aixeco";
        private String Seu = "ja m'assec";
        private String Estirat = "ja m'estiro";
        private boolean dret = false;
        private boolean estirat = true;
        private boolean assegut = false;
        private boolean viu = true;

        
        public String mor() {
                if (esViu()) {
                    vides--;
                    if (vides > 0) {
                        return "auch";
                    } else {
                        viu = false;
                        vides = 0;
                        return "ximpún";
                    }
                } else {
                    return "...";
                }
        }

        public String reviu() {
                String devolver = "";
                vides=0;
                if (!esViu()) {
                    vides=1;
                    viu = true;
                    devolver= "guai!";
                } else if (esViu()){
                    devolver = "...";
                }
                return devolver;
                
        }

        public String reviu(int numVides) {
                String devolver = "";
                if (esViu()) {
                    devolver = "...";
                } else if(!esViu() && numVides>=1){
                    vides = numVides;
                    viu = true;
                    devolver = "guai!";
                }else{
                        devolver = "...";
                }
                return devolver;
        }
        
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
                if(!posicio.equals("assegut")){
                        posicio = "assegut";
                        estirat = false;
                        dret=false;
                        assegut=true;
                        return Seu;
                }
                posicio="assegut";
                estirat = false;
                dret=false;
                assegut=true;
                return res;
        }

        public String estirat() {
                String res = "passo de fer res";
                if(!posicio.equals("estirat")){
                        posicio="estirat";
                        estirat = true;
                        dret=false;
                        assegut=false;
                        return Estirat;
                }
                posicio="estirat";
                estirat = true;
                dret=false;
                assegut=false;
                return res;
        }
        
        public String aixecat() {   
                String res = "passo de fer res";
                if(!posicio.equals("dret")){
                        posicio="dret";
                        estirat = false;
                        dret=true;
                        assegut=false;
                        return Aixecat;
                }
                posicio="dret";
                estirat = false;
                dret=true;
                assegut=false;
                return res;

        }
        public boolean esDret(){
               
                return dret;
         
        }
        public boolean esAssegut(){
                
                
                return assegut;
         
        }
        public boolean esEstirat(){
               
                
                return estirat;
         
        }
        public boolean esViu(){ 
               if (vides > 0) {
                return true;    
                }
                return false;
        }
}
