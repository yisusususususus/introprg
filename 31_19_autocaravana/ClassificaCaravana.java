/*
 * Aquest programa em dira tipus de caravana per el seu preu
 * i en mostrara depedent del preu el tipus de caravana que teniem
 */
public class ClassificaCaravana {
    public static void main(String[] args) {
        int preu = Integer.parseInt(args[0]);
        if (preu < 50000) {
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
