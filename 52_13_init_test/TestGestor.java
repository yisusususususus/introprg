/*
*Es necessita un mecanisme per garantir que les modificacions al codi no trencaran funcionalitats, realitzant proves unitàries que confirmen el correcte funcionament del mètode Client.informe().
*/
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import java.util.ArrayList;

public class TestGestor {
    private ArrayList<Lloguer> lloguers;

    @Test
    public void testInformeClientDemo() {
        Client demo = GestorLite.creaClientDemo();
        this.lloguers = demo.getLloguers();
        String expected = String.format("Informe de lloguers del client %s (%s)\n", demo.getNom(), demo.getNif());
        int total = 0;
        for (Lloguer lloguer : lloguers) {
            int precio;
            if (lloguer.getVehicle().getMarca().equals("Seat")) {
                precio = 90;
            } else if (lloguer.getVehicle().getMarca().equals("Tata")) {
                precio = 180;
            } else {
                precio = 540;
            }
            total += precio;
            expected += String.format("    %s %s: %d%s€\n", lloguer.getVehicle().getMarca(), lloguer.getVehicle().getModel(), precio, ".0");
        }
        expected += String.format("Import a pagar: %d.0€\n", total);
        expected += "Punts guanyats: 4\n";
        assertEquals(expected, demo.informe());
    }
}



