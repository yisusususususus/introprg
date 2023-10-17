public class TresEnOrdre {
    public static void main(String[] args) {
        System.out.println("Primer?");
        int primer = Integer.parseInt(Entrada.readLine());
        System.out.println("Segon?");
        int segon = Integer.parseInt(Entrada.readLine());
        System.out.println("Tercer?");
        int tercer = Integer.parseInt(Entrada.readLine());
        if (primer < segon && segon< tercer) {
                System.out.println(primer + " , " + segon + " i " + tercer);
        } else {
                System.out.println(primer + " , " + tercer + " i " + segon);
        }    
        if (segon < primer && primer< tercer) {
                System.out.println(segon + " , " + primer + " i " + tercer);
        } else {
                System.out.println(segon + " , " + tercer + " i " + primer);
        }
        if (tercer < segon && segon< primer) {
                System.out.println(tercer + " , " + segon + " i " + primer);
        } else {
                System.out.println(tercer + " , " + primer + " i " + segon);
        }    
    }
}
