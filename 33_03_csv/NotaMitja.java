/*
*
*/
public class NotaMitja {
     public static void main(String[] args) {
          String linia = "Eleftèria Ortiz Luján,7,8,5,7,8,9";
          String[] elements = linia.split(",");
          System.out.println("La línia té " + elements.length + " elements");
          for (int i=0; i<elements.length; i++) {
              System.out.printf("Element %d: %s%n", i, elements[i]);
          }
     }
}

















public class ProcesaLiniaCSV {
     public static void main(String[] args) {
          String linia = "Eleftèria Ortiz Luján,7,8,5,7,8,9";
          String[] elements = linia.split(",");
          System.out.println("La línia té " + elements.length + " elements");
          for (int i=0; i<elements.length; i++) {
              System.out.printf("Element %d: %s%n", i, elements[i]);
          }
     }
}
