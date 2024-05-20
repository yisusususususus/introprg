/*
* Les classes Vehicle, Lloguer i Client amb accessors per a les seves propietats, assegurant getters i setters per a les propietats no estàtiques i definint les relacions necessàries, com ara la relació entre Lloguer i Vehicle. En Client, assegura't que es pugui afegir un lloguer a la llista de lloguers del client.
*/
import java.util.ArrayList;
public class Client {
	private String nif;
	private String nom;
	private String telefon;
	ArrayList<Lloguer> lloguers = new ArrayList<Lloguer>();
	
	public Client(String nif, String nom, String telefon) {
		this.nif = nif;
		this.nom = nom;
		this.telefon = telefon;
		this.lloguers = new ArrayList<Lloguer>();
	}
	
	public String getNif()     { return nif; }
	public String getNom()     { return nom; }
	public String getTelefon() { return telefon; }
	public Lloguer getLloguers(int posicio) { return lloguers.get(posicio); }
	public int getSize() { return lloguers.size();}
	public void setLloguers(Lloguer lloguer) { this.lloguers.add(lloguer);}
	public void setNif(String nif) { this.nif = nif; }
	public void setNom(String nom) { this.nom = nom; }
	public void setTelefon(String telefon) { this.telefon = telefon; }
	
	private double quantitatPerLloguer(Lloguer lloguer){
            double quantitat = 0;
            switch (lloguer.getVehicle().getCategoria()) {
                case Vehicle.BASIC:
                    quantitat += 3;
                    if (lloguer.getDies() > 3) {
                        quantitat += (lloguer.getDies() - 3) * 1.5;
                    }
                    break;
                case Vehicle.GENERAL:
                    quantitat += 4;
                    if (lloguer.getDies() > 2) {
                        quantitat += (lloguer.getDies() - 2) * 2.5;
                    }
                    break;
                case Vehicle.LUXE:
                    quantitat += lloguer.getDies() * 6;
                    break;
            }
            
            return quantitat;
        }
        
	public String informe() {
        double total = 0;
        int bonificacions = 0;
        String resultat = "Informe de lloguers del client " +
            getNom() +
            " (" + getNif() + ")\n";
        for (Lloguer lloguer: lloguers) {
            double quantitat = quantitatPerLloguer(lloguer);

            bonificacions ++;

            if (lloguer.getVehicle().getCategoria() == Vehicle.LUXE &&
                    lloguer.getDies()>1 ) {
                bonificacions ++;
            }

            resultat += "\t" +
                lloguer.getVehicle().getMarca() +
                " " +
                lloguer.getVehicle().getModel() + ": " +
                (quantitat * 30) + "€" + "\n";
            total += quantitat * 30;
        }

        resultat += "Import a pagar: " + total + "€\n" +
            "Punts guanyats: " + bonificacions + "\n";
        return resultat;
	}
}
