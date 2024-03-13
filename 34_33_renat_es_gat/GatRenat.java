/*
*El programa define las clases Gat y GatRenat, donde GatRenat es una subclase de Gat que hereda
*propiedades como vidas y posicion. 
*/
public class GatRenat extends Gat {
    public boolean esViu() {
        // Utiliza getVides() heredado de Gat
        return getVides() > 0;
    }

    public boolean esDret() {
        // Utiliza getPosicio() heredado de Gat
        return "dret".equals(getPosicio());
    }

    public boolean esAssegut() {
        // Utiliza getPosicio() heredado de Gat
        return "assegut".equals(getPosicio());
    }

    public boolean esEstirat() {
        // Utiliza getPosicio() heredado de Gat
        return "estirat".equals(getPosicio());
    }

    public String aixecat() {
        return "ja m'aixeco";
    }

    public String seu() {
        return "ja m'assec";
    }

    public String estirat() {
        return "ja m'estiro";
    }
}
