package ilu2;

public class Calculateur {

	String input;
	
	public String ajoute(String input) {
		int somme = 0 ;
		
		if (input.isBlank()) {
			return Integer.toString(somme);
		}
		
		String Chaine[] = input.split(",\\s*");
		
		for (int i = 0; i<Chaine.length; i++) {
			if (Integer.parseInt(Chaine[i])<0) {
				return "erreur";
			} else if  (Integer.parseInt(Chaine[i])<1000) {
				somme += Integer.parseInt(Chaine[i]);
			}
		}
		return Integer.toString(somme);	
	}
}
