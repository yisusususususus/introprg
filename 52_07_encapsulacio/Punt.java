/*
*Modifica la classe Punt per utilitzar una matriu d'enters de dues dimensions, on coord[0] representa *la coordenada x i coord[1] la coordenada y. Garanteix que els tests TestPunt i TestSegment passin *sense cap modificació.
*/
public class Punt {
            private int x = 0;
            public int getX() {
                return this.x;
            }
            public void setX(int numero) {
                this.x = numero;
            }
            private int y = 0;
            public int getY() {
                return this.y;
            }
            public void setY(int numero) {
                this.y = numero;
            }
            public Punt(int x, int y) {
                 this.x = x;
                 this.y = y;
             }
             public void suma(Punt p) { x+=p.x; y+=p.y;}
             @Override
             public String toString() {
                        return String.format("Punt(%d, %d)", x, y);
             }
}
