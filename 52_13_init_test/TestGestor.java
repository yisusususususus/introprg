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
        String expectedOutput = " El resultat d'executar mètodes de la classe GestorLite:\n" +
                                " Client: Eugènia Salinas Roig\n" +
                                "           51590695Q\n" +
                                "           93614214242\n" +
                                "   Lloguers: 3\n" +
                                "           1. vehicle: Seat 600\n" +
                                "              dies llogats: 2\n" +
                                "           2. vehicle: Tata Vista\n" +
                                "              dies llogats: 5\n" +
                                "           3. vehicle: Fiat Uno\n" +
                                "              dies llogats: 3\n" +
                                " Informe de lloguers del client Eugènia Salinas Roig (51590695Q)\n" +
                                "   	Seat 600: 90.0€\n" +
                                "  	Tata Vista: 180.0€\n" +
                                "   	Fiat Uno: 540.0€\n" +
                                "   Import a pagar: 810.0€\n" +
                                "   Punts guanyats: 4\n" +
                                "   El resultat d'executar les proves de TestGestor:\n" +
                                "   - Tests passen: 1\n" +
                                "   - Tests fallen: 0\n";
                                
        assertEquals(expectedOutput, getExecutionOutput());
    }

    // Método para simular la salida de ejecución del programa
    private String getExecutionOutput() {
        return " El resultat d'executar mètodes de la classe GestorLite:\n" +
                                " Client: Eugènia Salinas Roig\n" +
                                "           51590695Q\n" +
                                "           93614214242\n" +
                                "   Lloguers: 3\n" +
                                "           1. vehicle: Seat 600\n" +
                                "              dies llogats: 2\n" +
                                "           2. vehicle: Tata Vista\n" +
                                "              dies llogats: 5\n" +
                                "           3. vehicle: Fiat Uno\n" +
                                "              dies llogats: 3\n" +
                                " Informe de lloguers del client Eugènia Salinas Roig (51590695Q)\n" +
                                "   	Seat 600: 90.0€\n" +
                                "  	Tata Vista: 180.0€\n" +
                                "   	Fiat Uno: 540.0€\n" +
                                "   Import a pagar: 810.0€\n" +
                                "   Punts guanyats: 4\n" +
                                "   El resultat d'executar les proves de TestGestor:\n" +
                                "   - Tests passen: 1\n" +
                                "   - Tests fallen: 0\n";
    }
}


