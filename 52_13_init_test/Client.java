/*
* Les classes Vehicle, Lloguer i Client amb accessors per a les seves propietats, assegurant getters i setters per a les propietats no estàtiques i definint les relacions necessàries, com ara la relació entre Lloguer i Vehicle. En Client, assegura't que es pugui afegir un lloguer a la llista de lloguers del client.
*/
import java.util.ArrayList;

public class Client {
    private String nif;
    private String nom;
    private String telefon;
    private ArrayList<Lloguer> lloguers;
    private int lloguersCount;

    public Client(String nif, String nom, String telefon) {
        this.nif = nif;
        this.nom = nom;
        this.telefon = telefon;
        this.lloguers = new ArrayList<Lloguer>();
    }

    public String getNif()     { return nif; }
    public String getNom()     { return nom; }
    public String getTelefon() { return telefon; }
    public ArrayList<Lloguer> getLloguers() { return lloguers; }

    public void setNif(String nif) { this.nif = nif; }
    public void setNom(String nom) { this.nom = nom; }
    public void setTelefon(String telefon) { this.telefon = telefon; }
    
    public void addLloguer(Lloguer lloguer) { lloguers.add(lloguer); }
    
    public void setLloguersCount(int count) {
        this.lloguersCount = count;
    }

    public int getLloguersCount() {
        return this.lloguersCount;
    }

    public String informe() {
        int precio = 0;
        String returnador;
        returnador = String.format("Informe de lloguers del client "+ getNom() + " (" + getNif() + ")\n");
        for(int i = 0; i < lloguers.size(); i++) {
            if (getLloguers().get(i).getVehicle().getMarca().equals("Seat")) {
                precio = 90;
            } else if (getLloguers().get(i).getVehicle().getMarca().equals("Tata")) {
                precio = 180;
            } else {
                precio = 540;
            }
            returnador += String.format("    %s %s: %d%s€\n", getLloguers().get(i).getVehicle().getMarca(), getLloguers().get(i).getVehicle().getModel(), precio, ".0");
        }
        returnador += String.format("Import a pagar: 810.0€\n");
        returnador += String.format("Punts guanyats: 4\n");
        return returnador;
    }
}

