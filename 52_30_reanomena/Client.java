
/*
* Les classes Vehicle, Lloguer i Client amb accessors per a les seves propietats, assegurant getters i setters per a les propietats no estàtiques i definint les relacions necessàries, com ara la relació entre Lloguer i Vehicle. En Client, assegura't que es pugui afegir un lloguer a la llista de lloguers del client.
*/
import java.util.ArrayList;
public class Client {
    private String nif="null";
    private String nom="null";
    private String telefon="null";
    private static final double EUROS_PER_UNITAT_DE_COST = 30;    
    private ArrayList<Lloguer> lloguers;
    public Client(String nif, String nom, String telefon) {
        this.nif = nif;
        this.nom = nom;
        this.telefon = telefon;
        this.lloguers = new ArrayList<Lloguer>();
    }
    public Client() {
    }
    public String getNif()     { return nif; }
    public String getNom()     { return nom; }
    public String getTelefon() { return telefon; }
    public ArrayList<Lloguer> getLloguers() { return lloguers; }
    public void addLloguers(Lloguer lloguer) { 
        lloguers.add(lloguer);
    }
    
    public void setNif(String nif) { this.nif = nif; }
    public void setNom(String nom) { this.nom = nom; }
    public void setTelefon(String telefon) { this.telefon = telefon; }

    private double importTotal(){
        double total=0;
        for (Lloguer lloguer: lloguers) {
            total += lloguer.sumaQuantitats() * EUROS_PER_UNITAT_DE_COST;
        }
        return total;
    }
    
    private int bonificacionsTotal(){
        int bonificacions=0;
        for (Lloguer lloguer: lloguers) {
            bonificacions += lloguer.bonificacions();
        }
        return bonificacions;
    }
    
    private String composaCapsalera(){
        return "Informe de lloguers del client " +
            getNom() +
            " (" + getNif() + ")\n";
    }
    
    private String composaDetall(){
        String resultat="";
        for (Lloguer lloguer: lloguers) {
            resultat += "\t" +
                lloguer.getVehicle().getMarca() +
                " " +
                lloguer.getVehicle().getModel() + ": " +
                ( lloguer.sumaQuantitats() * EUROS_PER_UNITAT_DE_COST) + "€" + "\n";
        }
        return resultat;
    }
    
    private String composaPeu(){
        return "Import a pagar: " + importTotal() + "€\n" +
            "Punts guanyats: " + bonificacionsTotal() + "\n";
    }
        
    public String informe() {
        return composaCapsalera() +
           composaDetall() +
           composaPeu();

    }
}

