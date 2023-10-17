/*
 * Aquest programa em dira dependent del numero un dia de la setmana pero amb el switch y d'una altra manera
 * i en mostrara depedent del numero un dia de la setmana
 */
public class DiaSetmanaSwitchExpr {
    public static void main(String[] args) {

        int month = Integer.parseInt(args[0]);
        String monthString;
        switch (month) {
            case 1:  monthString = "Dilluns";
                     break;
            case 2:  monthString = "Dimarts";
                     break;
            case 3:  monthString = "Dimecres";
                     break;
            case 4:  monthString = "Dijous";
                     break;
            case 5:  monthString = "Divendres";
                     break;
            case 6:  monthString = "Dissabte";
                     break;
            case 7:  monthString = "Diumenge";
                     break;
            default: monthString = "Error";
                     break;
        }
        System.out.println(monthString);
    }
}
