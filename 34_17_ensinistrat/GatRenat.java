/*
* Programa que et diu com esta el GatRenat depenent de com esta et dona una resposta o un altre
* El resultat et diu com esta el GatRenat depenent de la seva postura 
*/
public class GatRenat {
        private String Aixecat = "ja m'aixeco";
        private String Seu = "ja m'assec";
        private String Estirat = "ja m'estiro";
        private boolean esAssegut = true;
        private boolean esEstirat = false;
        private boolean esDret = false;

        public String seu() {
                String res = "passo de fer res";
                if(!esAssegut){
                        esEstirat = false;
                        esDret=false;
                        esAssegut=true;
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
                        return Aixecat;
                }
                return res;

        }
}
