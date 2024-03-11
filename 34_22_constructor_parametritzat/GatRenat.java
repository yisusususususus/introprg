/*
* En el programa se añade la propiedad posicio a la clase GatRenat y se inicializa con "estirat" en el constructor.
* El metodo toString() se modifica para mostrar la informacion de posicio junto a las vidas.
*/
public class GatRenat {
    private int vides;
    private String posicio;
    
    public GatRenat(int novesVides, String posicioInicial) {
        vides = novesVides;
        posicio = posicioInicial;
    }
    
    public int getVides() { return vides; }
    
    public String getPosicio() { return posicio; }
    
    @Override
    public String toString() {
        return String.format("Vides: %d. Posició: %s", vides, posicio);
    }
    /*public static void main(String[] args) {
        GatRenat renat = new GatRenat(7);
        System.out.println(renat);
    }*/
    
    public static void main(String[] args) {
    System.out.println(new GatRenat(7, "estirat"));
    }
}
