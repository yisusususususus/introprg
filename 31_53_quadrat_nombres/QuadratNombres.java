/*
 * Programa que em diu un quadrat dels nombres que el dic
 * el resultat sera un quadrat del nombre que li he dit
 */
 public class QuadratNombres {
    public static void main(String[] args) {
        System.out.println("Valor final?");
        int final1 = Integer.parseInt(Entrada.readLine());
        if (final1 >= 1 && final1 <= 9) {
        for (int linia=1; 
                linia <= final1; 
                linia++) {
        for (int columna=1; 
                columna <= final1; 
                columna++) {
                System.out.print(" " + columna);
        }
        System.out.println();
        }
        } else {
        System.out.println("Valor inadequat");
        }
}
}
