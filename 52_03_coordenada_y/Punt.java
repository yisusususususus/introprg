/*
* Demanen afegir el mètode getY() a la classe Punt, comprovant primer que no compila mitjançant un nou test a TestPunt anomenat constructorDefecteYZero(). Després, amplia la classe Punt amb el mètode getY() que retorna 0 per assegurar que el codi passi totes les proves. Finalment, verifica que la classe "UsaPunt" també funcioni correctament, imprimint les coordenades que han d'estar inicialitzades a zero.
*/
public class Punt {
    public int getX() { return 0; }
    public int getY() { return 0; }
}
