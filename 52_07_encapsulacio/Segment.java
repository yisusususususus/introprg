/*
*Modifica la classe Punt per utilitzar una matriu d'enters de dues dimensions, on coord[0] representa *la coordenada x i coord[1] la coordenada y. Garanteix que els tests TestPunt i TestSegment passin *sense cap modificació.
*/
public class Segment {
        private Punt p1;
        private Punt p2;
        int x1 = 0;
        int y1 = 0;
        int x2 = 0;
        int y2 = 0;

        public Segment() {
                // Crear instancias de Punt con coordenadas predeterminadas
                this.p1 = new Punt(0, 0);
                this.p2 = new Punt(0, 0);
        }

        public Segment(Punt p1, Punt p2) {
                this.p1 = p1;
                this.p2 = p2;
        }

        public Punt getP1() {
                return this.p1;
        }

        public Punt getP2() {
                return this.p2;
        }

        public void setP1(Punt p1) {
                this.p1 = p1;
        }

        public void setP2(Punt p2) {
                this.p2 = p2;
        }

        public double longitud() {
                x1 = p1.getX();
                y1 = p1.getY();
                x2 = p2.getX();
                y2 = p2.getY();
                double longitud = Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
                return longitud;
        }

        @Override
        public String toString() {
                return "Segment(" + p1 + ", " + p2 + ")";
        }
}
