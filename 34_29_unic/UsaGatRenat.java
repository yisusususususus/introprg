/*
* En el programa se añade la propiedad posicio a la clase GatRenat y se inicializa con "estirat" en el constructor.
* El metodo toString() se modifica para mostrar la informacion de posicio junto a las vidas.
*/
public class UsaGatRenat {
        public static void main(String[] args) {
                GatRenat renat = GatRenat.getInstancia();
                System.out.println("Inicialment Renat està " + renat.getPosicio());
                for (String posicio : args) {
                        canviaPosicio(posicio);
                        System.out.println("Ara està " + renat.getPosicio());
                }
        }

        private static void canviaPosicio(String novaPosicio) {
                if (novaPosicio.equals("estirat") || novaPosicio.equals("1")) {
                        novaPosicio = "estirat";
                        
                } else if (novaPosicio.equals("assegut") || novaPosicio .equals("2")) {
                        novaPosicio = "assegut";
                        
                } else if (novaPosicio.equals("dret") || novaPosicio.equals("3")) {
                        novaPosicio = "dret";
                       
                }
                GatRenat.getInstancia().setPosicio(novaPosicio);
        }
}

