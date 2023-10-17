public class Pagament {
    public static void main(String[] args) {
        System.out.println("Preu?");
        double preu = Double.parseDouble(Entrada.readLine());
        System.out.println("Paga?");
        double paga = Double.parseDouble(Entrada.readLine());
        if (preu < paga) {
            double resultat = paga - preu;
            System.out.println("Sobren " + resultat);
        } else if (preu > paga) {
            double resultat = preu - paga;
            System.out.println("Falten " + resultat);
        } else if (preu == paga) {
            System.out.println("No sobra ni falta res");
        } 
    }
}
