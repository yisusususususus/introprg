/*
 * Programa que em diu un triangle
 * el resultat sera un triangle
 */
 public class Triangle {
    public static void main(String[] args) {
        System.out.println("quants?");
        int nombre = Integer.parseInt(Entrada.readLine());
                for (int vegades=1;
                        vegades <= nombre;
                        vegades++) {
                for (int linia=9;
                        linia >= 0;
                        linia--) {
                for (int columna=0; 
                        columna <9;
                        columna++) {
                        if (columna >= linia) {
                                System.out.print(columna);
                        } else {
                                System.out.print(".");
                        }                
                }
                for (int columna=9;
                        columna >= 0;
                        columna--) {
                     if (columna >= linia) {
                        System.out.print(columna);
                     } else {
                        System.out.print(".");
                     }
                }
                System.out.println();
                }
                }
                
}
}

