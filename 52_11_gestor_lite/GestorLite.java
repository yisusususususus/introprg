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
                client.setLloguersCount(3);
                client.addLloguer(new Lloguer(new Vehicle("Seat", "600", Vehicle.BASIC), 2));
                client.addLloguer(new Lloguer(new Vehicle("Tata", "Vista", Vehicle.BASIC), 5));
                client.addLloguer(new Lloguer(new Vehicle("Fiat", "Uno", Vehicle.LUXE), 3));
                return client;
        }
        public static void mostraClient (Client client) {
                System.out.printf("Client: %s%n                 %s%n            %s%nLloguers: %d%n", client.getNom(), client.getNif(), client.getTelefon(), client.getLloguers().size());
                for (int i = 0; i < client.getLloguers().size(); i++) {
                        System.out.printf("             %d. vehicle: %s %s%n            dies llogats: %d%n", i+1, client.getLloguers().get(i).getVehicle().getMarca(),client.getLloguers().get(i).getVehicle().getModel(),client.getLloguers().get(i).getDies());
                }
        }
}
