/*
* Programa que et diu com esta al inici i al final i si té vides el GatRenat
* El resultat et diu si tens vides i en quina postura 
*/
public class GatRenat {
        private int vides = 7;
        private String posicio = "estirat";
        private boolean viu = true;
        private boolean dret = true;
        private boolean estirat = true;
        private boolean assegut = true;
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
        
        public boolean esViu(){ 
                if (vides>0){
                        viu = true;
                } else {
                        viu = false;   
                }
                return viu;    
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
}
