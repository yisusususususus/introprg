public class indenracio {
    public static void main(String[] args) {
        int numero = Integer.parseInt(args[0]);
        String resultat = (numero % 2 == 0 ) ? "parell" : "senar";
        System.out.println(numero + " es un numero " + resultat);
        /* █████ Aquí el codi amb l'estructura condicional */
    }
}
