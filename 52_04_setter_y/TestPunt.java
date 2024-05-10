/*
*Demanen afegir el mètode setY() a la classe Punt, seguint un procediment similar al de setX(), verificant primer que falli, després realitzant els canvis necessaris perquè passin les proves. Després d'això, s'espera que la classe "UsaPunt" funcioni correctament, definint les coordenades amb els arguments d'entrada.
*/
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
public class TestPunt {
    @Test
    public void constructor() {
        // comprova que Punt() pugui ser cridat
        new Punt();
    }
            @Test
            public void constructorDefecteXZero() {
                // comprova que Punt() deixi a 0 la propietat x de Punt
                Punt p = new Punt();
                Assertions.assertEquals(0, p.getX());
            }
            @Test
            public void constructorDefecteYZero() {
                // comprova que Punt() deixi a 0 la propietat y de Punt
                Punt p = new Punt();
                Assertions.assertEquals(0, p.getY());
            }
            @Test
            public void setX42() {
                Punt p = new Punt();
                p.setX(42);
                Assertions.assertEquals(42, p.getX());
            }
            @Test
            public void setY42() {
                Punt p = new Punt();
                p.setY(42);
                Assertions.assertEquals(42, p.getY());
            }
}
