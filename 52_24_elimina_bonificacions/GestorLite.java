
/*
*La classe GestorLite proporciona mètodes estàtics per provar el codi, incloent la creació d'un client demo i la visualització dels seus detalls. El mètode main() demostra l'ús bàsic de la classe. El client demo té el nom Eugènia Salinas Roig, NIF 51590695Q i telèfon 93614214242, amb 3 lloguers, incloent un Seat 600 i un Tata Vista com a categoria bàsica, i un Fiat Uno com a categoria luxe.
*/
public class GestorLite {
		public static void main(String[] args) {
				Client demo = creaClientDemo();
				mostraClient(demo);
		}
		public static Client creaClientDemo() {
				Client client = new Client("51590695Q", "Eugènia Salinas Roig", "93614214242");
				Vehicle vehicle1 = new Vehicle("Seat","600",2);
				Vehicle vehicle2 = new Vehicle("Tata","Vista",4);
				Vehicle vehicle3 = new Vehicle("Fiat","Uno",5);
				Lloguer lloguer1 = new Lloguer(vehicle1,2);
				Lloguer lloguer2 = new Lloguer(vehicle2,5);
				Lloguer lloguer3 = new Lloguer(vehicle3,3);
				client.setLloguers(lloguer1);
				client.setLloguers(lloguer2);
				client.setLloguers(lloguer3);
				return client;
		}
		public static void mostraClient(Client client) {
				System.out.printf("Client: %s%n        %s%n        %s%nLloguers: %s%n", client.getNom(),client.getNif(),client.getTelefon(),client.getSize());
				for (int i = 0; i < client.getSize(); i++) {
						System.out.printf("        %d. vehicle: %s %s%n           dies llogats: %d%n", i+1,client.getLloguers(i).getVehicle().getMarca(),client.getLloguers(i).getVehicle().getModel(),client.getLloguers(i).getDies());
				}
		}
}

