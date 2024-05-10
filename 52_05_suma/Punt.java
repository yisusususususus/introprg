/*
* Demanen afegir un nou test per verificar que el mètode "suma" de la classe Punt funcioni correctament, afegint el codi proporcionat. Després d'executar les proves, s'espera que el codi d'exemple "UsaPunt" també funcioni correctament. No es demana modificar els tests previs, simplement afegir nous tests a TestPunt.java.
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
}
