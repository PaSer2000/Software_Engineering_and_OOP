package menu;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import domain.LivreRecettes;
import domain.Recette;
import main.DirecteurRecettes;

public class IntText {
	
	private static DirecteurRecettes directeurRecettes;
	private static LivreRecettes livreRecettes;
	
	public static void mainMenu() {
		
		System.out.println("Bienvenu au livre de recettes!\n");

		
		System.out.println("1. Rechercher une recette");
		// ouvre interface: utilisateur tape le nom de la recette
	
		System.out.println("2. Ajouter une recette");
		// ouvre interface de création de recettes: ingrédients, quantités, temps, nombre de personnes, étapes des instructions
		
		System.out.println("3. Eliminer une recette");
		// ouvre interface: on trouve toutes les recettes puis on choisi une et on confirme
		
		System.out.println("4. Editer une recette");
		// ouvre interface: utlisateur tape le nom de la recette
		// puis ouvre interface: toutes le infos sont présentés et l'utilisateur decide quoi changer
		
		System.out.println("0. Sortir\n");
		// sortir du logiciel
		
		
		
		// on pourra ajouter des focntionnalités:
		// planification de repas
		// catégories de recettes: salade, soupe, desert, etc...
		// liste d'ingrédients disponibles
		
		
		
		try {
			int userInput = Integer.parseInt(inputOutput("Sélectionnez ce que vous voulez faire."));

			if (userInput >= 0 && userInput <=4) {
				
				if (userInput == 1) rechercheRecette();
				if (userInput == 2) ajouterRecette();
				if (userInput == 3) eliminerRecette();				
				if (userInput == 4) editerRecette();
				if (userInput == 0) System.exit(0);
				
			} else {
				System.out.println("Mettre un chiffre entre 0 - 4");
				mainMenu();
			}
		} catch (NumberFormatException e) {
			System.out.println("Mettre un chiffre entre 0 - 4");
			mainMenu();
		}
	}
	
	/*------------------------------------------------------------------------------------------------------------*/

	public static void rechercheRecette() {
		Recette[] recettes = directeurRecettes.getRecettes();
		for(int i = 0; i < recettes.length; i++) {
			if (recettes[0] == null) {
				System.out.println("Pas de recettes ajoutés ... ");
				break;
			}
			
			if (recettes[i] != null) {
				System.out.println((i+1) + ". " + recettes[i].getNom());
			}
		}
		affichageRecette(recetteSelectionnee("Sélectionnez le numéro de la recette que vous voulez voir."));
	}
	
	/*------------------------------------------------------------------------------------------------------------*/
	
	public static void affichageRecette(int numeroRecetteChoisie) {
	    Recette recette = (livreRecettes.getRecettes())[numeroRecetteChoisie - 1];

	    if (recette != null) {
	        System.out.println("Nom de la recette : " + recette.getNom());
	        System.out.println("Nombre de personnes : " + recette.getNombrePersonnes());
	        System.out.println("Temps de réalisation : " + recette.getTempsRecette() + " minutes");

	        // Affichage des ingrédients et quantités
	        System.out.println("Ingrédients :");
	        String[] ingredients = recette.getTabIngredients();
	        String[] quantites = recette.getTabQuantites();
	        
	        if (ingredients != null && quantites != null && ingredients.length == quantites.length) {
	            for (int i = 0; i < ingredients.length; i++) {
	                System.out.println("- " + ingredients[i] + ": " + quantites[i]);
	            }
	        } else {
	            System.out.println("Erreur dans les données des ingrédients et des quantités.");
	        }

	        // Affichage des étapes
	        System.out.println("Étapes :");
	        String[] etapes = recette.getTabEtapes();
	        
	        if (etapes != null) {
	            for (int i = 0; i < etapes.length; i++) {
	                System.out.println((i + 1) + ". " + etapes[i]);
	            }
	        } else {
	            System.out.println("Aucune étape trouvée.");
	        }

	        System.out.println();
	    } else {
	        System.out.println("La recette avec le numéro " + numeroRecetteChoisie + " n'existe pas.");
	    }
	}


	/*------------------------------------------------------------------------------------------------------------*/

	public static void ajouterRecette() {

		//Lecture du nom de la recette
		String nom = inputOutput("\nNom de la recette : ");

		//Lecture du nombre de personnes par recette
		int nombrePersonnes = Integer.parseInt(inputOutput("\nPour combien de personnes est la recette ? "));		
		
		//Lecture du temps d'élaboration de la recette
		String tempsRecette = inputOutput("\nEn combien de minutes la recette peut-être réalisée ? ");	
		
		//Lecture du nombre d'ingrédients de la recette
		int nombreIngredients = Integer.parseInt(inputOutput("\nCombien d'ingrédients a votre recette ? "));

        String[] tabIngredients = new String[nombreIngredients];
        String[] tabQuantites = new String[nombreIngredients];
		
		for (int i = 0; i<nombreIngredients; i++) {
			tabIngredients[i] = inputOutput("\nQuel est l'ingrédient "+ i +" ? ");
			tabQuantites[i] = inputOutput("Quelle est la quantité de l'ingrédient "+ i + " ? ");
		}
		
        int nombreEtapes = Integer.parseInt(inputOutput("Combien d'étapes a la recette : "));

        String[] tabEtapes = new String[nombreEtapes];
        
		for (int i = 0; i<nombreEtapes; i++) {
			tabEtapes[i] = inputOutput("\nQuelle est l'étape "+ i +" ? ");
		}
		
		Recette r = new Recette();
		
		try {
			r.setNom(nom);
			r.setNombrePersonnes(nombrePersonnes);
			r.setTempsRecette(tempsRecette);
			r.setNombreIngredients(nombreIngredients);
			r.setNombreEtapes(nombreEtapes);

			boolean recetteAjoutee = directeurRecettes.ajouterRecette(r);

			if(recetteAjoutee) {
				System.out.println(nom + " ajouté correctement.\n");
			} else {
				System.out.println(nom + " non ajouté.\n");
			}
		} finally {
			mainMenu();
		}
	}
	
	/*------------------------------------------------------------------------------------------------------------*/
	
	public static void eliminerRecette() {
		Recette[] recettes  = directeurRecettes.getRecettes();
		for(int i = 0; i < recettes.length; i++) {
			if (recettes[i] != null) {
				System.out.println((i+1) + ". " + recettes[i].getNom());
			}
		}
		int recetteAEliminer = recetteSelectionnee("Sélectionnez le numéro de la recette à éliminer.");

		if(recetteAEliminer < 0) {
			mainMenu();
		}

		String recetteEliminee = directeurRecettes.eliminerRecette(recetteAEliminer);

		if (recetteEliminee != null) {
			System.out.println(recetteEliminee + " eliminée correctement.\n");
		} else {
			System.out.println("La recette selectionée n'existe pas.\n");
		}
		mainMenu();
	}
	
	/*------------------------------------------------------------------------------------------------------------*/
	
	public static void editerRecette() {
		Recette[] recettes = directeurRecettes.getRecettes();
		for(int i = 0; i < recettes.length; i++) {
			if (recettes[i] != null) {
				System.out.println((i+1) + ". " + recettes[i].getNom());
			}
		}
		int recetteAEditer = recetteSelectionnee("Sélectionnez le numéro de la recette à éditer.");

		if(recetteAEditer < 0) {
			mainMenu();
		}

		//Lecture du nom de la recette
		String nom = inputOutput("\nNom de la recette : ");

		//Lecture du nombre de personnes par recette
		int nombrePersonnes = Integer.parseInt(inputOutput("\nPour combien de personnes est la recette ? "));		
		
		//Lecture du temps d'élaboration de la recette
		String tempsRecette = inputOutput("\nEn combien de minutes la recette peut-être réalisée ? ");	
		
		//Lecture du nombre d'ingrédients de la recette
		int nombreIngredients = Integer.parseInt(inputOutput("\nCombien d'ingrédients a votre recette ? "));

        String[] tabIngredients = new String[nombreIngredients];
        String[] tabQuantites = new String[nombreIngredients];
		
		for (int i = 0; i<nombreIngredients; i++) {
			tabIngredients[i] = inputOutput("\nQuel est l'ingrédient "+ i +" ? ");
			tabQuantites[i] = inputOutput("Quelle est la quantité de l'ingrédient "+ i + " ? ");
		}
		
        int nombreEtapes = Integer.parseInt(inputOutput("Combien d'étapes a la recette : "));

        String[] tabEtapes = new String[nombreEtapes];
        
		for (int i = 0; i<nombreEtapes; i++) {
			tabEtapes[i] = inputOutput("\nQuelle est l'étape "+ i +" ? ");
		}

		Recette nouvelleRecette = new Recette();
		
		try {
			nouvelleRecette.setNom(nom);
			nouvelleRecette.setNombrePersonnes(nombrePersonnes);
			nouvelleRecette.setTempsRecette(tempsRecette);
			nouvelleRecette.setNombreIngredients(nombreIngredients);
			nouvelleRecette.setNombreEtapes(nombreEtapes);

			String recetteEditee = directeurRecettes.editerRecette(recetteAEditer, nouvelleRecette);

			if (recetteEditee != null) {
				System.out.println(recetteEditee + " éditée correctement.\n");
			}
			else {
				System.out.println(recetteEditee + " n'a pas pu être éditée.\n");
			}
		} finally {
			mainMenu();
		}
	}
	
	/*------------------------------------------------------------------------------------------------------------*/
	
	private static int recetteSelectionnee(String message) {
		String selectionUtilisateur = inputOutput(message);
		int recette = 0;
		try {
			recette = Integer.parseInt(selectionUtilisateur) - 1;
			if (recette >= 0 && recette <=LivreRecettes.NB_RECETTES) {
				//do nothing here.
			} else {
				recette = -1;
			}
		} catch (NumberFormatException e) {
			System.out.println("Sélectionnez un numéro entre 1-"+LivreRecettes.NB_RECETTES+".");
			recette = -1;
		}
		return recette;
	}
	
	private static String inputOutput(String message) {
		System.out.println(message);
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String returnString = "";
		try {
			returnString = br.readLine();
		}
		catch (IOException e){
			System.out.println("Erreur en lecture de valeur");
			mainMenu();
		}
		return returnString;
	}
	
	/*------------------------------------------------------------------------------------------------------------*/

    public static void main(String[] args) {
        directeurRecettes = new DirecteurRecettes();

    }
}
