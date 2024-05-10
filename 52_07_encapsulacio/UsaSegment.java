/*
*Modifica la classe Punt per utilitzar una matriu d'enters de dues dimensions, on coord[0] representa *la coordenada x i coord[1] la coordenada y. Garanteix que els tests TestPunt i TestSegment passin *sense cap modificació.
*/
public class UsaSegment {
     public static void main(String[] args){
         int x1 = 0;// args[0] si hi és i és enter, o 0 altrament
         int y1 = 0;// args[1] si hi és i és enter, o 0 altrament
         int x2 = 0;// args[2] si hi és i és enter, o 0 altrament
         int y2 = 0;// args[3] si hi és i és enter, o 0 altrament
         if (args.length >= 1 && UtilString.esEnter(args[0])) {
                x1 = Integer.parseInt(args[0]);
         } else {
                x1 = 0;
         }     
         if (args.length >= 2 && UtilString.esEnter(args[1])) {
                y1 = Integer.parseInt(args[1]);
         } else {
                y1 = 0;
         }
         if (args.length >= 3 && UtilString.esEnter(args[2])) {
                x2 = Integer.parseInt(args[2]);
         } else {
                x2 = 0;
         }
         if (args.length >= 4 && UtilString.esEnter(args[3])) {
                y2 = Integer.parseInt(args[3]);
         } else {
                y2 = 0;
         }
         Punt punt1 = new Punt(x1, y1);
         Punt punt2 = new Punt(x2, y2);
         Segment segment1 = new Segment(punt1, punt2);
         Segment segment2 = new Segment();
         segment2.setP1(segment1.getP2());
         segment2.setP2(segment1.getP1());
         System.out.printf("p1: %s%n", punt1);
         System.out.printf("p2: %s%n", punt2);
         System.out.printf("s1: %s s1.longitud: %.02f%n", segment1, segment1.longitud());
         System.out.printf("s2: %s s2.longitud: %.02f%n", segment2, segment2.longitud());
     }
 }
