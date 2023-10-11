public class indenracio {
    public static void main(String[] args) {
        System.out.println("Digues un numero");
        int numero = Integer.parseInt(args[0]);
        String resultat = (numero % 2 == 0 ) ? "parell" : "senar";
        System.out.println(numero + " es un numero " + resultat);
        /* █████ Aquí el codi amb l'estructura condicional */
    }
}
