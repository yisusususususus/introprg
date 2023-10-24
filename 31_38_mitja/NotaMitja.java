/*
 * Programa que em diu la nota mitja dels valors
 * el resultat sera la nota mitja dels valors
 */
public class NotaMitja {
    public static void main(String[] args) {

        int suma = 0;
        int mitja = 0; 

        System.out.println("Introdueix un valor");
        int valor = Integer.parseInt(Entrada.readLine());
        if (valor<0){
                System.out.println("Cap nota vàlida introduïda");
        }

        while (valor >= 0 && valor <= 100) {
            suma = suma + valor;
            mitja = mitja + 1;
            System.out.println("Introdueix un valor");
            valor = Integer.parseInt(Entrada.readLine());
        }
        while (valor >= 0 && valor <= 100) {
            suma = suma + valor;
            mitja = mitja + 1;
            System.out.println("Introdueix un valor");
            valor = Integer.parseInt(Entrada.readLine());
        }
        while (valor >= 0 && valor <= 100) {
            suma = suma + valor;
            mitja = mitja + 1;
            System.out.println("Introdueix un valor");
            valor = Integer.parseInt(Entrada.readLine());
        }
        System.out.println("La mitja de les notes vàlides és " + (suma/mitja));
    }
}
