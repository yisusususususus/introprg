 /*
 * Programa que et diu la vides del gat renat y tambe la seva posicio inicial i final
 * El resultat sera les vides que te i la seva posicio
 */
public class GatRenat {
        private int vides = 7;
        public int getVides(){
                return vides;
        }
        public void setVides(int novesVides) {   // modifica el nombre de vides si ens donen un de vàlid
                if (novesVides >= 0) {
                    vides = novesVides;
                }
        }
        private String posicio = "estirat";
        public String getPosicio() {
                return posicio;
        }
        public void setPosicio(String novesPosicio) {   
                if (novesPosicio.equals("dret") || novesPosicio.equals("assegut") || novesPosicio.equals("estirat")) {
                    posicio = novesPosicio;
                }
        }
        
}
