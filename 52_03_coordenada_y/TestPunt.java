/*
* Demanen afegir el mètode getY() a la classe Punt, comprovant primer que no compila mitjançant un nou test a TestPunt anomenat constructorDefecteYZero(). Després, amplia la classe Punt amb el mètode getY() que retorna 0 per assegurar que el codi passi totes les proves. Finalment, verifica que la classe "UsaPunt" també funcioni correctament, imprimint les coordenades que han d'estar inicialitzades a zero.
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
}
