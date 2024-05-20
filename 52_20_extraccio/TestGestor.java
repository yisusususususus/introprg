/*
*Es necessita un mecanisme per garantir que les modificacions al codi no trencaran funcionalitats, realitzant proves unitàries que confirmen el correcte funcionament del mètode Client.informe().
*/
import org.junit.Test;
import jdk.jfr.Timestamp;
import static org.junit.Assert.assertEquals;
import java.util.ArrayList;
public class TestGestor {

    @Test
    public void test1() {
        Client client = GestorLite.creaClientDemo();
        String valorEsperat = "Informe de lloguers del client Eugènia Salinas Roig (51590695Q)\n" +
            "\tSeat 600: 90.0€\n" +
            "\tTata Vista: 180.0€\n" +
            "\tFiat Uno: 540.0€\n" +
            "Import a pagar: 810.0€\n" +
            "Punts guanyats: 4\n";
        String valorObtingut = client.informe();
        assertEquals(valorEsperat, valorObtingut);
    }
    
    @Test
    public void test2(){
        Client client = new Client("12341234A", "Eugènia Salinas Roig", "93614214242");
        Vehicle vehicle = new Vehicle("Seat", "600", Vehicle.BASIC);
        Lloguer lloguer = new Lloguer(vehicle, 5);
        client.getLloguers().add(lloguer);
        assertEquals(lloguer, client.getLloguers().get(0));
    }

    @Test
    public void test3(){
        new Lloguer();
    } 
        
    @Test
    public void test4() {
        new Lloguer(new Vehicle("Seat","600",Vehicle.BASIC), 1);
    }
     
    @Test
    public void test5(){
        new Client();
    } 
        
    @Test
    public void test6() {
        new Client("51590695Q","Eugènia Salinas Roig","93614214242");
    }
    
    @Test
    public void test7(){
        new Vehicle();
    } 
      
    @Test
    public void test8() {
        new Vehicle("Seat","600",Vehicle.BASIC);
    }
       
    @Test
    public void test9() {
        Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
        Lloguer lloguer = new Lloguer(new Vehicle("Seat","600",Vehicle.BASIC), 1);
        client.addLloguers(lloguer);
        assertEquals(lloguer, client.getLloguers().get(0));
    }
    
    @Test
    public void test10() {
        Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
        Lloguer lloguer = new Lloguer(new Vehicle("Seat","600",Vehicle.BASIC), 2);
        client.addLloguers(lloguer);
        assertEquals(lloguer, client.getLloguers().get(0));
    }

    @Test
    public void test11() {
        Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
        Lloguer lloguer = new Lloguer(new Vehicle("Seat","600",Vehicle.BASIC), 3);
        client.addLloguers(lloguer);
        assertEquals(lloguer, client.getLloguers().get(0));
    }
    
    @Test
    public void test12() {
        Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
        Lloguer lloguer = new Lloguer(new Vehicle("Seat","600",Vehicle.BASIC), 5);
        client.addLloguers(lloguer);
        assertEquals(lloguer, client.getLloguers().get(0));
    }

    @Test
    public void test13() {
        Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
        Lloguer lloguer1 = new Lloguer(new Vehicle("Seat","600",Vehicle.BASIC), 1);
        client.addLloguers(lloguer1);
        Lloguer lloguer2 = new Lloguer(new Vehicle("Seattt","60000",Vehicle.BASIC), 1);
        client.addLloguers(lloguer2);
        assertEquals(lloguer1, client.getLloguers().get(0));
        assertEquals(lloguer2, client.getLloguers().get(1));
    }
    
    @Test
    public void test14() {
        Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
        Lloguer lloguer1 = new Lloguer(new Vehicle("Seat","600",Vehicle.BASIC), 2);
        client.addLloguers(lloguer1);
        Lloguer lloguer2 = new Lloguer(new Vehicle("Seattt","60000",Vehicle.BASIC), 2);
        client.addLloguers(lloguer2);
        assertEquals(lloguer1, client.getLloguers().get(0));
        assertEquals(lloguer2, client.getLloguers().get(1));
    }
    
    @Test
    public void tets15() {
        Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
        Lloguer lloguer1 = new Lloguer(new Vehicle("Seat","600",Vehicle.BASIC), 3);
        client.addLloguers(lloguer1);
        Lloguer lloguer2 = new Lloguer(new Vehicle("Seattt","60000",Vehicle.BASIC), 3);
        client.addLloguers(lloguer2);
        assertEquals(lloguer1, client.getLloguers().get(0));
        assertEquals(lloguer2, client.getLloguers().get(1));
    }
    
    @Test
    public void test16() {
        Client client = new Client("51590695Q","Eugènia Salinas Roig","93614214242");
        Lloguer lloguer1 = new Lloguer(new Vehicle("Seat","600",Vehicle.BASIC), 5);
        client.addLloguers(lloguer1);
        Lloguer lloguer2 = new Lloguer(new Vehicle("Seattt","60000",Vehicle.BASIC), 5);
        client.addLloguers(lloguer2);
        assertEquals(lloguer1, client.getLloguers().get(0));
        assertEquals(lloguer2, client.getLloguers().get(1));
    }

}

