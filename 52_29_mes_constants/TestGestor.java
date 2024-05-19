
/*
*Es necessita un mecanisme per garantir que les modificacions al codi no trencaran funcionalitats, realitzant proves unitàries que confirmen el correcte funcionament del mètode Client.informe().
*/
import org.junit.Test;
import jdk.jfr.Timestamp;
import static org.junit.Assert.assertEquals;
import java.util.ArrayList;
public class TestGestor {
		@Test
		public void Prova1() {
				Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
				Vehicle vehicle1 = new Vehicle("Seat","600",2);
				Vehicle vehicle2 = new Vehicle("Tata","Vista",4);
				Vehicle vehicle3 = new Vehicle("Fiat","Uno",5);
				Lloguer lloguer1 = new Lloguer(vehicle1,2);
				Lloguer lloguer2 = new Lloguer(vehicle2,4);
				Lloguer lloguer3 = new Lloguer(vehicle3,5);
				client.setLloguers(lloguer1);
				client.setLloguers(lloguer2);
				client.setLloguers(lloguer3);
				String resultatEsperat;
				int precio = 0;
				int suma = 0;
				resultatEsperat = String.format("Informe de lloguers del client "+ client.getNom() + " (" + client.getNif() + ")\n");
				for(int i = 0; i < client.getSize(); i++) {
						if (client.getLloguers(i).getVehicle().getMarca().equals("Seat")) {
								precio = 90;
								suma += precio;
						} else if (client.getLloguers(i).getVehicle().getMarca().equals("Tata")) {
								precio = 180;
								suma += precio;
						} else {
								precio = 540;
								suma += precio;
						}
						resultatEsperat += String.format("	%s %s: %d%s€\n",client.getLloguers(i).getVehicle().getMarca(),client.getLloguers(i).getVehicle().getModel(),precio,".0");
				}
				resultatEsperat += String.format("Import a pagar: "+ suma+".0€\n");
				resultatEsperat += String.format("Punts guanyats: 4\n");
				assertEquals(resultatEsperat, client.informe());
		}
		@Test 
		public void prova2() {
				Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
				client.setNif("51590695Q");
				assertEquals("51590695Q",client.getNif());
		}
		@Test
		public void prova3() {
				Client client = new Client("49297007A", "Joel","677442280");
				String resultatEsperat = String.format("Informe de lloguers del client "+ client.getNom() + " (" + client.getNif() + ")\n");
				resultatEsperat+="Aquest client no te cap lloguer registrat";
				assertEquals(resultatEsperat, client.informe());

		}
		@Test 
		public void prova4() {
				Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242"); 
				client.setTelefon("93614214242");
				assertEquals("93614214242",client.getTelefon());
		}
		@Test 
		public void prova5() {
				Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
				client.setNom("Eugènia Salinas Roig");
				assertEquals("Eugènia Salinas Roig",client.getNom());
		}
		@Test 
		public void prova6() {
				Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
				assertEquals(0,client.getSize());
		}
		@Test 
		public void prova7() {
				Client client = new Client("49297007A", "Joel","677442280");
				Vehicle vehicle1 = new Vehicle("Seat","600",2);
				Lloguer lloguer1 = new Lloguer(vehicle1,2);
				client.setLloguers(lloguer1);
				assertEquals(lloguer1, client.getLloguers(0));
		}
		@Test 
		public void prova8() {
				Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
				Vehicle vehicle1 = new Vehicle("Seat","600",2);
				Lloguer lloguer1 = new Lloguer(vehicle1,2);
				client.setLloguers(lloguer1);
				assertEquals(1,client.getSize());
		}
		@Test 
		public void prova9() {
				Client client = new Client("51590695Q","Eugènia Salinas Roig","");
				assertEquals("",client.getTelefon());
		}
		@Test 
		public void prova10() {
				Client client = new Client("51590695Q","","93614214242"); 
				assertEquals("",client.getNom());
		}
		@Test 
		public void prova11() {
				Client client = new Client("","Eugènia Salinas Roig","93614214242"); 
				assertEquals("",client.getNif());
		}
		@Test
		public void Prova12() {
				Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
				Vehicle vehicle1 = new Vehicle("Seat","600",2);
				Vehicle vehicle2 = new Vehicle("Tata","Vista",4);
				Vehicle vehicle3 = new Vehicle("Fiat","Uno",5);
				Lloguer lloguer1 = new Lloguer(vehicle1,2);
				Lloguer lloguer2 = new Lloguer(vehicle2,4);
				Lloguer lloguer3 = new Lloguer(vehicle3,5);
				client.setLloguers(lloguer1);
				client.setLloguers(lloguer2);
				client.setLloguers(lloguer3);
				String resultatEsperat;
				int precio = 0;
				int suma = 0;
				resultatEsperat = String.format("Informe de lloguers del client "+ client.getNom() + " (" + client.getNif() + ")\n");
				for(int i = 0; i < client.getSize(); i++) {
						if (client.getLloguers(i).getVehicle().getMarca().equals("Seat")) {
								precio = 90;
								suma += precio;
						} else if (client.getLloguers(i).getVehicle().getMarca().equals("Tata")) {
								precio = 180;
								suma += precio;
						} else {
								precio = 540;
								suma += precio;
						}
						resultatEsperat += String.format("	%s %s: %d%s€\n",client.getLloguers(i).getVehicle().getMarca(),client.getLloguers(i).getVehicle().getModel(),precio,".0");
				}
				resultatEsperat += String.format("Import a pagar: "+ suma+".0€\n");
				resultatEsperat += String.format("Punts guanyats: 4\n");
				assertEquals(resultatEsperat, client.informe());
		}
		@Test
		public void Prova13() {
				Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
				Vehicle vehicle1 = new Vehicle("Seat","600",2);
				Vehicle vehicle2 = new Vehicle("Tata","Vista",4);
				Vehicle vehicle3 = new Vehicle("Fiat","Uno",5);
				Lloguer lloguer1 = new Lloguer(vehicle1,2);
				Lloguer lloguer2 = new Lloguer(vehicle2,4);
				Lloguer lloguer3 = new Lloguer(vehicle3,5);
				client.setLloguers(lloguer1);
				client.setLloguers(lloguer2);
				client.setLloguers(lloguer3);
				String resultatEsperat;
				int precio = 0;
				int suma = 0;
				resultatEsperat = String.format("Informe de lloguers del client "+ client.getNom() + " (" + client.getNif() + ")\n");
				for(int i = 0; i < client.getSize(); i++) {
						if (client.getLloguers(i).getVehicle().getMarca().equals("Seat")) {
								precio = 90;
								suma += precio;
						} else if (client.getLloguers(i).getVehicle().getMarca().equals("Tata")) {
								precio = 180;
								suma += precio;
						} else {
								precio = 540;
								suma += precio;
						}
						resultatEsperat += String.format("	%s %s: %d%s€\n",client.getLloguers(i).getVehicle().getMarca(),client.getLloguers(i).getVehicle().getModel(),precio,".0");
				}
				resultatEsperat += String.format("Import a pagar: "+ suma+".0€\n");
				resultatEsperat += String.format("Punts guanyats: 4\n");
				assertEquals(resultatEsperat, client.informe());
		}
		@Test
		public void Prova14() {
				Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
				Vehicle vehicle1 = new Vehicle("Seat","600",2);
				Vehicle vehicle2 = new Vehicle("Tata","Vista",4);
				Vehicle vehicle3 = new Vehicle("Fiat","Uno",5);
				Lloguer lloguer1 = new Lloguer(vehicle1,2);
				Lloguer lloguer2 = new Lloguer(vehicle2,4);
				Lloguer lloguer3 = new Lloguer(vehicle3,5);
				client.setLloguers(lloguer1);
				client.setLloguers(lloguer2);
				client.setLloguers(lloguer3);
				String resultatEsperat;
				int precio = 0;
				int suma = 0;
				resultatEsperat = String.format("Informe de lloguers del client "+ client.getNom() + " (" + client.getNif() + ")\n");
				for(int i = 0; i < client.getSize(); i++) {
						if (client.getLloguers(i).getVehicle().getMarca().equals("Seat")) {
								precio = 90;
								suma += precio;
						} else if (client.getLloguers(i).getVehicle().getMarca().equals("Tata")) {
								precio = 180;
								suma += precio;
						} else {
								precio = 540;
								suma += precio;
						}
						resultatEsperat += String.format("	%s %s: %d%s€\n",client.getLloguers(i).getVehicle().getMarca(),client.getLloguers(i).getVehicle().getModel(),precio,".0");
				}
				resultatEsperat += String.format("Import a pagar: "+ suma+".0€\n");
				resultatEsperat += String.format("Punts guanyats: 4\n");
				assertEquals(resultatEsperat, client.informe());
		}
		@Test
		public void Prova15() {
				Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
				Vehicle vehicle1 = new Vehicle("Seat","600",2);
				Vehicle vehicle2 = new Vehicle("Tata","Vista",4);
				Vehicle vehicle3 = new Vehicle("Fiat","Uno",5);
				Lloguer lloguer1 = new Lloguer(vehicle1,2);
				Lloguer lloguer2 = new Lloguer(vehicle2,4);
				Lloguer lloguer3 = new Lloguer(vehicle3,5);
				client.setLloguers(lloguer1);
				client.setLloguers(lloguer2);
				client.setLloguers(lloguer3);
				String resultatEsperat;
				int precio = 0;
				int suma = 0;
				resultatEsperat = String.format("Informe de lloguers del client "+ client.getNom() + " (" + client.getNif() + ")\n");
				for(int i = 0; i < client.getSize(); i++) {
						if (client.getLloguers(i).getVehicle().getMarca().equals("Seat")) {
								precio = 90;
								suma += precio;
						} else if (client.getLloguers(i).getVehicle().getMarca().equals("Tata")) {
								precio = 180;
								suma += precio;
						} else {
								precio = 540;
								suma += precio;
						}
						resultatEsperat += String.format("	%s %s: %d%s€\n",client.getLloguers(i).getVehicle().getMarca(),client.getLloguers(i).getVehicle().getModel(),precio,".0");
				}
				resultatEsperat += String.format("Import a pagar: "+ suma+".0€\n");
				resultatEsperat += String.format("Punts guanyats: 4\n");
				assertEquals(resultatEsperat, client.informe());
		}
		@Test
		public void Prova16() {
				Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
				Vehicle vehicle1 = new Vehicle("Seat","600",2);
				Vehicle vehicle2 = new Vehicle("Tata","Vista",4);
				Vehicle vehicle3 = new Vehicle("Fiat","Uno",5);
				Lloguer lloguer1 = new Lloguer(vehicle1,2);
				Lloguer lloguer2 = new Lloguer(vehicle2,4);
				Lloguer lloguer3 = new Lloguer(vehicle3,5);
				client.setLloguers(lloguer1);
				client.setLloguers(lloguer2);
				client.setLloguers(lloguer3);
				String resultatEsperat;
				int precio = 0;
				int suma = 0;
				resultatEsperat = String.format("Informe de lloguers del client "+ client.getNom() + " (" + client.getNif() + ")\n");
				for(int i = 0; i < client.getSize(); i++) {
						if (client.getLloguers(i).getVehicle().getMarca().equals("Seat")) {
								precio = 90;
								suma += precio;
						} else if (client.getLloguers(i).getVehicle().getMarca().equals("Tata")) {
								precio = 180;
								suma += precio;
						} else {
								precio = 540;
								suma += precio;
						}
						resultatEsperat += String.format("	%s %s: %d%s€\n",client.getLloguers(i).getVehicle().getMarca(),client.getLloguers(i).getVehicle().getModel(),precio,".0");
				}
				resultatEsperat += String.format("Import a pagar: "+ suma+".0€\n");
				resultatEsperat += String.format("Punts guanyats: 4\n");
				assertEquals(resultatEsperat, client.informe());
		}
}

