/*
 * Programa que em diu un un triangle del numero que li ha dit el client
 * el resultat sera un triangle del numero creixent que ha posat el client
 */
 public class TriangleInvertit {
    public static void main(String[] args) {
        System.out.println("Nombre?");
        int nombre = Integer.parseInt(Entrada.readLine());
        if (nombre > 0) {
        for (int linia=nombre; 
                linia >= 1; 
                linia--) {
        for (int columna=1; 
                columna <= linia; 
                columna++) {
                if (columna != linia) {
                System.out.print(columna + ", ");
                } else if (columna == linia) {
                System.out.print(columna);
                }
        }
        System.out.println();
        } 
}
}
}
