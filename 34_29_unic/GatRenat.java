/*
* En el programa se añade la propiedad posicio a la clase GatRenat y se inicializa con "estirat" en el constructor.
* El metodo toString() se modifica para mostrar la informacion de posicio junto a las vidas.
*/
public class GatRenat {
    private static GatRenat instancia;
    private int vides;
    private String posicio;

    private GatRenat() {
        vides = 7;
        posicio = "estirat";
    }

    public static GatRenat getInstancia() {
        if (instancia == null) {
            instancia = new GatRenat();
        }
        return instancia;
    }

    public static GatRenat getInstancia(int vides) {
        if (instancia == null) {
            instancia = new GatRenat();
        }
        instancia.setVides(vides);
        return instancia;
    }

    public static GatRenat getInstancia(String posicio) {
        if (instancia == null) {
            instancia = new GatRenat();
        }
        instancia.setPosicio(posicio);
        return instancia;
    }

    public static GatRenat getInstancia(int vides, String posicio) {
        if (instancia == null) {
            instancia = new GatRenat();
        }
        instancia.setVides(vides);
        instancia.setPosicio(posicio);
        return instancia;
    }

    public int getVides() {
        return vides;
    }

    public void setVides(int novesVides) {
        if (novesVides >= 0) {
            vides = novesVides;
        }
    }

    public String getPosicio() {
        return posicio;
    }

    public void setPosicio(String novaPosicio) {
        if (posicioValida(novaPosicio)) {
            posicio = novaPosicio;
        }
    }

    private boolean posicioValida(String posicio) {
        return posicio.equals("estirat") || posicio.equals("dret") || posicio.equals("assegut");
    }

    @Override
    public String toString() {
        return String.format("Vides: %d. Posició: %s", vides, posicio);
    }
}

