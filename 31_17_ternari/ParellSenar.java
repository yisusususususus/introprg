public class ParellSenar {
    public static void main(String[] args) {
        int numero = Integer.parseInt(args[0]);
        int resultat = (numero % 2 == 0) ?  1 : 2;
        if (resultat == 1) {
                System.out.println("El número " + numero + " és parell");
        } else  {
                System.out.println("El número " + numero + " és senar");
        }
    }
}
