package test;

import domain.Recette;
import domain.LivreRecettes;
import main.DirecteurRecettes;
import menu.IntText;

public class Scenarios {
	
	
	private static Recette rec;
	private static LivreRecettes livRec;
	private static DirecteurRecettes dirRec;
	private static IntText iText;

    public static void scenarioMenuPrincipal() {
        System.out.println("Scenario : Menu Principal\n");
        IntText.mainMenu();
    }
    
    public static void scenarioAjouterRecette() {
        System.out.println("Scenario : Ajouter Recette\n");
        IntText.ajouterRecette();
    }
    
    public static void scenarioEliminerRecette() {
        System.out.println("Scenario : Eliminer Recette\n");
        IntText.eliminerRecette();
    }
    
    public static void scenarioRechercherRecette() {
        System.out.println("Scenario : Rechercher Recetten\n");
        IntText.rechercheRecette();
    }
    
    public static void main(String[] args) {
        scenarioMenuPrincipal();        
    }
	
}
