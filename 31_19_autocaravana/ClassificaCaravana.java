public class ClassificaCaravana {
    public static void main(String[] args) {
        int preu = Integer.parseInt(args[0]);
        if (preu <= 50000) {
                System.out.println("Econòmica");
        } else {
                if (preu <= 175000) {
                        System.out.println("General");
                } else {
                        System.out.println("Luxe");
                }
        }
        }
}
