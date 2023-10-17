/*
 * Aquest programa em dira si es parell o senar sense utilitzar el if
 * i en mostrara si es parell o senar
 */
public class ParellSenar {
    public static void main(String[] args) {
        int numero = Integer.parseInt(args[0]);
        String resultat = (numero % 2 == 0) ? "parell" : "senar";
        System.out.println("El número " + numero + " és " + resultat);
    }
}
