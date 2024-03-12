/*
* En el programa se añade la propiedad posicio a la clase GatRenat y se inicializa con "estirat" en el constructor.
* El metodo toString() se modifica para mostrar la informacion de posicio junto a las vidas.
*/
public class GatRenat {
    private int vides = 7;
    private String posicio;

    public GatRenat() {
    }

    public GatRenat(int vides) {
        this(); // Reutilitza el constructor per defecte
        setVides(vides);
    }

    public GatRenat(String posicio) {
        this(); // Reutilitza el constructor per defecte
        setPosicio(posicio);
    }

    public GatRenat(int vides, String posicio) {
        this.vides = vides;
        this.posicio = posicio;
    }

    public int getVides() { return vides; }

    public void setVides(int novesVides) {
        if (novesVides >= 0) {
            vides = novesVides;
        } 
    }

    public String getPosicio() { return posicio; }

    public void setPosicio(String posicioInicial) {
        if (posicioValida(posicioInicial)) {
            posicio = posicioInicial;
        } else {
            posicio = "estirat";
        }
    }

    private boolean posicioValida(String posicio) {
        return posicio.equals("estirat") || posicio.equals("dret") || posicio.equals("assegut");
    }

    @Override
    public String toString() {
        return String.format("Vides: %d. Posició: %s", vides, posicio);
    }

    public static void main(String[] args) {
        GatRenat[] renats = {
                new GatRenat(),         // tot per defecte
                new GatRenat(8),        // 8 vides i posició per defecte
                new GatRenat("dret"),   // posició dret i vides per defecte
                new GatRenat(8, "dret") // 8 vides i posició dret

        };
        for (GatRenat renat: renats) {
                System.out.println(renat);
        }
     }
}
