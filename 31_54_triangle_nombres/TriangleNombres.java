/*
 * Programa que em diu un un triangle del numero que li ha dit el client
 * el resultat sera un triangle del numero creixent que ha posat el client
 */
 public class TriangleNombres {
    public static void main(String[] args) {
        System.out.println("Nombre?");
        int nombre = Integer.parseInt(Entrada.readLine());
        if (nombre > 0) {
        for (int linia=1; 
                linia <= nombre; 
                linia++) {
        for (int columna=nombre; 
                columna > 0; 
                columna--) {
                System.out.print(" " + columna);
        }
        System.out.println();
        }
        } else {
        System.out.println("Valor inadequat");
        }
}
}
