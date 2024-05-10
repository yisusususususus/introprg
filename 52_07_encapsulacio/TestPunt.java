/*
*Modifica la classe Punt per utilitzar una matriu d'enters de dues dimensions, on coord[0] representa *la coordenada x i coord[1] la coordenada y. Garanteix que els tests TestPunt i TestSegment passin *sense cap modificació.
*/
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
public class TestPunt {
                @Test
                public void constructor() {
                        // comprova que Punt() pugui ser cridat
                        new Punt(0, 0);
                }
                @Test
                public void constructorDefecteXZero() {
                        // comprova que Punt() deixi a 0 la propietat x de Punt
                        Punt p = new Punt(0, 0);
                        Assertions.assertEquals(0, p.getX());
                }
                @Test
                public void constructorDefecteYZero() {
                        // comprova que Punt() deixi a 0 la propietat y de Punt
                        Punt p = new Punt(0, 0);
                        Assertions.assertEquals(0, p.getY());
                }
                @Test
                public void setX42() {
                        Punt p = new Punt(0, 0);
                        p.setX(42);
                        Assertions.assertEquals(42, p.getX());
                }
                @Test
                public void setY42() {
                        Punt p = new Punt(0, 0);
                        p.setY(42);
                        Assertions.assertEquals(42, p.getY());
                }
                @Test
                public void constructorEspecific() {
                        Punt p = new Punt(1, 2);
                        Assertions.assertEquals(1, p.getX());
                        Assertions.assertEquals(2, p.getY());
                }
                @Test 
                public void suma() {
                        Punt p1 = new Punt(2,3);
                        Punt p2 = new Punt(3,4);
                        Punt p = new Punt(0, 0);
                        p1.suma(p2);
                        Assertions.assertAll(
                                () -> Assertions.assertEquals(5,p1.getX()),
                                () -> Assertions.assertEquals(7,p1.getY())
                        );
                }
}
