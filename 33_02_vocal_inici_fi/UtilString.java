/*
* Aqueste UtilString et mira totes les vocals posibles
* i despres depenent de si es una vocal d'aquesta llista et retornara true o false
*/
public class UtilString {
        public static boolean esVocal(char vocal) {
        
                if (vocal == ('a') || vocal == ('e') || vocal == ('i') || vocal == ('o') || vocal == ('u') || vocal == ('à') || vocal == ('á') || vocal == ('è') || vocal == ('é') || vocal == ('í') || vocal == ('ì') || vocal == ('ò') || vocal == ('ó') || vocal == ('ù') || vocal == ('ú') || vocal == ('ï') || vocal == ('ü') || vocal == ('A') || vocal == ('Á') || vocal == ('À') || vocal == ('E') || vocal == ('É') || vocal == ('È') || vocal == ('I') || vocal == ('Í') || vocal == ('Ì') || vocal == ('Ï') || vocal == ('O') || vocal == ('Ó') || vocal == ('Ò') || vocal == ('U') || vocal == ('Ú') || vocal == ('Ù') || vocal == ('Ü')) {
                return true;
                }
                return false;
        }
}
