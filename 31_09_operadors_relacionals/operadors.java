public class operadors {
    public static void main(String[] args) {
	System.out.println("la teva edat és superior als 18 anys");
	int edat = Integer.parseInt(Entrada.readLine());
	boolean edat1 = edat > 18;
	System.out.println(edat + " > " + 18 + " = " + edat1);
	
	System.out.println("tens menys de 5 germans");
	int germans = Integer.parseInt(Entrada.readLine());
	boolean germans1 = germans < 5;
	System.out.println(germans + " < " + 5 + " = " + germans1);
	
	System.out.println("la suma de 2 més 5 és igual a 7");
	int igual = Integer.parseInt(Entrada.readLine());
	int igual1 = Integer.parseInt(Entrada.readLine());
	boolean igual2 = igual == igual1;
	System.out.println(igual + " == " + igual1 + " = " + igual2);
	
	System.out.println("la suma de 2 més 5 és igual a 7");
	int diferent = Integer.parseInt(Entrada.readLine());
	int diferent1 = Integer.parseInt(Entrada.readLine());
	boolean diferent2 = diferent != diferent1;
	System.out.println(diferent + " != " + diferent1 + " = " + diferent2);
	
	System.out.println("l'any que ve seràs major d'edat");
	int major = Integer.parseInt(Entrada.readLine());
	boolean major1 = major >= 18;
	System.out.println(major + " >= " + 18 + " = " + major1);
	
	System.out.println("l'any passat encara no eres major d'edat");
	int menor = Integer.parseInt(Entrada.readLine());
	boolean menor1 = menor < 18;
	System.out.println(menor + " < " + 18 + " = " + menor1);
	
	System.out.println("tens com a molt 35 companys a classe");
	int companys = Integer.parseInt(Entrada.readLine());
	boolean companys1 = companys <= 35;
	System.out.println(companys + " <= " + 35 + " = " + companys1);
	
	System.out.println("tens tants companys a classe com anys");
	int classe = Integer.parseInt(Entrada.readLine());
	boolean classe1 = classe >= 19;
	System.out.println(classe + " >= " + 19 + " = " + classe1);
	
	System.out.println("el Renat té quatre potes");
	int renat = Integer.parseInt(Entrada.readLine());
	boolean renat1 = renat == 4;
	System.out.println(renat + " == " + 4 + " = " + renat1);
	
	System.out.println("estem a més de 28 graus");
	int graus = Integer.parseInt(Entrada.readLine());
	boolean graus1 = graus > 28;
	System.out.println(graus + " > " + 28 + " = " + graus1);
	
	System.out.println("estas mes de 7 hores al ordinador");
	int ordinador = Integer.parseInt(Entrada.readLine());
	boolean ordinador1 = ordinador > 7;
	System.out.println(ordinador + " > " + 7 + " = " + ordinador1);
	
	System.out.println("tens 2 o mes mascotes");
	int mascotes = Integer.parseInt(Entrada.readLine());
	boolean mascotes1 = mascotes >= 2;
	System.out.println(mascotes + " >= " + 2 + " = " + mascotes1);
    }
}
