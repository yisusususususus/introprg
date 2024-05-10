/*
*Demanen modificar la classe Punt per usar una matriu d'enters de dues dimensions per a les coordenades *x i y. L'objectiu és que els tests TestPunt i TestSegment passin sense alterar-los.
*/
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
public class TestSegment {
        @Test
        public void TestSegment(){
	        Segment seg = new Segment();
		Assertions.assertAll(
		        () -> Assertions.assertEquals(0, seg.getP1().getX()),
			() -> Assertions.assertEquals(0, seg.getP1().getY())
		);
	}
	@Test 
	public void TestEspecific() {
		Punt p1 = new Punt(1,2);
		Punt p2 = new Punt(3,4);
		Segment seg = new Segment(p1,p2);
		Assertions.assertAll(
		        () -> Assertions.assertEquals(p1, seg.getP1()),
			() -> Assertions.assertEquals(p2, seg.getP2())
		);
        }
	@Test
        public void TestLongitud() {
	        Segment seg = new Segment(new Punt(0,0), new Punt(0,0));
	        Assertions.assertEquals(0, seg.longitud());
	}
}
