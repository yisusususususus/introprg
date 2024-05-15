
/*
* Les classes Vehicle, Lloguer i Client amb accessors per a les seves propietats, assegurant getters i setters per a les propietats no estàtiques i definint les relacions necessàries, com ara la relació entre Lloguer i Vehicle. En Client, assegura't que es pugui afegir un lloguer a la llista de lloguers del client.
*/
public class Lloguer {
        private int dies;
        private Vehicle vehicle;
        public Lloguer(Vehicle vehicle, int dies) {
                this.dies = dies;
                this.vehicle = vehicle;
        }
        public int getDies() {
                return this.dies;
        }
	public Vehicle getVehicle() {
	        return this.vehicle;
	}
	
	public String informeLloguer() {
	        return "Vehicle: " + vehicle.getMarca() + " " + vehicle.getModel() + ", Dies llogats: " +dies;
        }
}

