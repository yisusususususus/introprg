/*
 * Programa que em diu el color que te el semafor
 * com resutat dependent del color em diu si puc corre, espera i passa
 * Y tambe es rederigeix al programa de utilitatsconfirmacio
 */
public class Semafor {
    public static void main(String[] args) {
        System.out.println("Ets major d'edat?");
        String resposta = Entrada.readLine();
        boolean confirma = UtilitatsConfirmacio.respostaABoolean(resposta);

        if (! confirma) {
                System.out.println("No pots fer servir aquest programa sense supervisió");
                return;
        } else { 
                System.out.println("Color?");
                String color = Entrada.readLine();
                        if (color.equals("groc")) {
                        System.out.println("corre!");
                        }
                        else if (color.equals("vermell")) {
                        System.out.println("espera");
                        }
                        else if (color.equals("verd")) {
                        System.out.println("passa");
                        } else {
                        System.out.println("ves a l'oculista");   
                        }   
        }
    }
}
      
