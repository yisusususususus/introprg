/*
*Demanen afegir el mètode setY() a la classe Punt, seguint un procediment similar al de setX(), verificant primer que falli, després realitzant els canvis necessaris perquè passin les proves. Després d'això, s'espera que la classe "UsaPunt" funcioni correctament, definint les coordenades amb els arguments d'entrada.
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
}
